package com.lexavault.application.intake;

import com.lexavault.application.context.TenantContext;
import com.lexavault.application.intake.command.UploadDocumentCommand;
import com.lexavault.application.intake.result.UploadDocumentResult;
import com.lexavault.application.port.in.UploadDocumentUseCase;
import com.lexavault.application.port.out.*;
import com.lexavault.application.service.AuditService;
import com.lexavault.application.service.CapabilityEnforcementService;
import com.lexavault.application.shared.ApplicationException;
import com.lexavault.application.shared.ResourceNotFoundException;
import com.lexavault.domain.artifact.Artifact;
import com.lexavault.domain.artifact.ArtifactType;
import com.lexavault.domain.audit.AuditAction;
import com.lexavault.domain.document.Document;
import com.lexavault.domain.event.DocumentEvents;
import com.lexavault.domain.shared.*;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;

/**
 * Uploads a PDF document to a package.
 * Validates, stores original, creates document/artifact, publishes events.
 */
public class UploadDocumentService implements UploadDocumentUseCase {

    private static final String CAPABILITY_MANUAL_INTAKE = "MANUAL_UPLOAD";

    private final PackageRepository packageRepository;
    private final DocumentRepository documentRepository;
    private final ArtifactRepository artifactRepository;
    private final StoragePort storagePort;
    private final DomainEventPublisher domainEventPublisher;
    private final AuditService auditService;
    private final CapabilityEnforcementService capabilityService;

    public UploadDocumentService(PackageRepository packageRepository,
                                 DocumentRepository documentRepository,
                                 ArtifactRepository artifactRepository,
                                 StoragePort storagePort,
                                 DomainEventPublisher domainEventPublisher,
                                 AuditService auditService,
                                 CapabilityEnforcementService capabilityService) {
        this.packageRepository = Objects.requireNonNull(packageRepository);
        this.documentRepository = Objects.requireNonNull(documentRepository);
        this.artifactRepository = Objects.requireNonNull(artifactRepository);
        this.storagePort = Objects.requireNonNull(storagePort);
        this.domainEventPublisher = Objects.requireNonNull(domainEventPublisher);
        this.auditService = Objects.requireNonNull(auditService);
        this.capabilityService = Objects.requireNonNull(capabilityService);
    }

    @Override
    public UploadDocumentResult execute(UploadDocumentCommand command, TenantContext ctx) {
        Objects.requireNonNull(command);
        Objects.requireNonNull(ctx);

        capabilityService.enforce(CAPABILITY_MANUAL_INTAKE, ctx);

        // Validate PDF mime type
        var mimeType = MimeType.of(command.mimeType());
        if (!mimeType.isPdf()) {
            throw new ApplicationException("Only PDF documents are supported in V1, got: " + command.mimeType());
        }

        // Load and validate package
        var pkg = packageRepository.findById(command.packageId(), ctx.tenantId())
                .orElseThrow(() -> new ResourceNotFoundException("DocumentPackage", command.packageId().toString()));

        if (pkg.isTerminal()) {
            throw new ApplicationException("Cannot upload document to package in terminal state: " + pkg.getStatus());
        }

        // Store original artifact
        var fileName = FileName.of(command.fileName());
        var storageRef = storagePort.store(
                ctx.tenantId(), command.packageId(), DocumentId.generate(),
                ArtifactType.ORIGINAL_PDF.name(), command.content(), command.fileSize(), mimeType);

        // Create document
        var document = Document.create(ctx.tenantId(), command.packageId(), fileName, mimeType, ctx.actor());
        var artifactId = ArtifactId.generate();

        // Create artifact record
        var artifact = Artifact.create(ctx.tenantId(), command.packageId(), document.getId(),
                ArtifactType.ORIGINAL_PDF, storageRef, ctx.actor());

        // Transition document
        document.markOriginalStored(artifact.getId());

        // Add document to package
        pkg.addDocument(document.getId());

        // Persist
        packageRepository.save(pkg);
        documentRepository.save(document);
        artifactRepository.save(artifact);

        // Publish events
        domainEventPublisher.publish(new DocumentEvents.DocumentUploaded(
                ctx.tenantId(), command.packageId(), document.getId(), ctx.correlationId(), Instant.now()));

        domainEventPublisher.publish(new DocumentEvents.OriginalArtifactStored(
                ctx.tenantId(), document.getId(), artifact.getId(), ctx.correlationId(), Instant.now()));

        auditService.publish(AuditAction.DOCUMENT_UPLOADED, "Document",
                document.getId().toString(),
                Map.of("fileName", command.fileName(), "packageId", command.packageId().toString()),
                ctx);

        return new UploadDocumentResult(document.getId(), artifact.getId(), document.getStatus());
    }
}

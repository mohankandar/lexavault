package com.lexavault.application.intake;

import com.lexavault.application.context.TenantContext;
import com.lexavault.application.intake.command.SubmitPackageCommand;
import com.lexavault.application.port.in.SubmitPackageUseCase;
import com.lexavault.application.port.out.DomainEventPublisher;
import com.lexavault.application.port.out.PackageRepository;
import com.lexavault.application.service.AuditService;
import com.lexavault.application.shared.ApplicationException;
import com.lexavault.application.shared.ResourceNotFoundException;
import com.lexavault.domain.audit.AuditAction;
import com.lexavault.domain.event.PackageEvents;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;

/**
 * Submits a package for processing.
 * Validates at least one document exists, transitions to PROCESSING, publishes events.
 * Does not implement actual document processing — that belongs in worker layer.
 */
public class SubmitPackageService implements SubmitPackageUseCase {

    private final PackageRepository packageRepository;
    private final DomainEventPublisher domainEventPublisher;
    private final AuditService auditService;

    public SubmitPackageService(PackageRepository packageRepository,
                                DomainEventPublisher domainEventPublisher,
                                AuditService auditService) {
        this.packageRepository = Objects.requireNonNull(packageRepository);
        this.domainEventPublisher = Objects.requireNonNull(domainEventPublisher);
        this.auditService = Objects.requireNonNull(auditService);
    }

    @Override
    public void execute(SubmitPackageCommand command, TenantContext ctx) {
        Objects.requireNonNull(command);
        Objects.requireNonNull(ctx);

        var pkg = packageRepository.findById(command.packageId(), ctx.tenantId())
                .orElseThrow(() -> new ResourceNotFoundException("DocumentPackage", command.packageId().toString()));

        if (pkg.documentCount() == 0) {
            throw new ApplicationException("Cannot submit a package with no documents");
        }

        // Transition to PROCESSING (validated by WorkflowStateMachine)
        pkg.submit(ctx.actor());

        packageRepository.save(pkg);

        domainEventPublisher.publish(new PackageEvents.PackageSubmitted(
                ctx.tenantId(), pkg.getId(), ctx.correlationId(), Instant.now()));

        auditService.publish(AuditAction.PACKAGE_CREATED, "DocumentPackage",
                pkg.getId().toString(),
                Map.of("action", "submitted", "documentCount", String.valueOf(pkg.documentCount())),
                ctx);
    }
}

package com.lexavault.application.intake;

import com.lexavault.application.context.TenantContext;
import com.lexavault.application.intake.command.CreatePackageCommand;
import com.lexavault.application.intake.result.CreatePackageResult;
import com.lexavault.application.port.in.CreatePackageUseCase;
import com.lexavault.application.port.out.AuditPort;
import com.lexavault.application.port.out.DomainEventPublisher;
import com.lexavault.application.port.out.PackageRepository;
import com.lexavault.application.service.AuditService;
import com.lexavault.application.service.CapabilityEnforcementService;
import com.lexavault.domain.audit.AuditAction;
import com.lexavault.domain.event.PackageReceived;
import com.lexavault.domain.packageaggregate.DocumentPackage;
import com.lexavault.domain.packageaggregate.PackageMetadata;
import com.lexavault.domain.packageaggregate.PackageType;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;

/**
 * Creates a new DocumentPackage.
 * Validates tenant capability, persists, publishes events.
 */
public class CreatePackageService implements CreatePackageUseCase {

    private static final String CAPABILITY_MANUAL_INTAKE = "MANUAL_UPLOAD";

    private final PackageRepository packageRepository;
    private final DomainEventPublisher domainEventPublisher;
    private final AuditService auditService;
    private final CapabilityEnforcementService capabilityService;

    public CreatePackageService(PackageRepository packageRepository,
                                DomainEventPublisher domainEventPublisher,
                                AuditService auditService,
                                CapabilityEnforcementService capabilityService) {
        this.packageRepository = Objects.requireNonNull(packageRepository);
        this.domainEventPublisher = Objects.requireNonNull(domainEventPublisher);
        this.auditService = Objects.requireNonNull(auditService);
        this.capabilityService = Objects.requireNonNull(capabilityService);
    }

    @Override
    public CreatePackageResult execute(CreatePackageCommand command, TenantContext ctx) {
        Objects.requireNonNull(command);
        Objects.requireNonNull(ctx);

        capabilityService.enforce(CAPABILITY_MANUAL_INTAKE, ctx);

        var pkg = DocumentPackage.create(
                ctx.tenantId(),
                PackageType.of(command.packageTypeCode()),
                PackageMetadata.of(command.metadata()),
                ctx.actor()
        );

        packageRepository.save(pkg);

        domainEventPublisher.publish(new PackageReceived(
                ctx.tenantId(), pkg.getId(), ctx.correlationId(), Instant.now()));

        auditService.publish(AuditAction.PACKAGE_CREATED, "DocumentPackage",
                pkg.getId().toString(), Map.of("packageType", command.packageTypeCode()), ctx);

        return new CreatePackageResult(pkg.getId(), pkg.getStatus());
    }
}

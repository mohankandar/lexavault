package com.lexavault.application.service;

import com.lexavault.application.context.TenantContext;
import com.lexavault.application.port.out.AuditPort;
import com.lexavault.domain.audit.AuditAction;
import com.lexavault.domain.audit.AuditOutcome;
import com.lexavault.domain.audit.AuditRecord;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;

/**
 * Application service for publishing audit events.
 * Enriches with tenant context, timestamp, correlation ID.
 * Audit metadata must never include raw sensitive values.
 */
public class AuditService {

    private final AuditPort auditPort;

    public AuditService(AuditPort auditPort) {
        this.auditPort = Objects.requireNonNull(auditPort);
    }

    public void publish(AuditAction action, String resourceType, String resourceId,
                        Map<String, String> metadata, TenantContext ctx) {
        publish(action, resourceType, resourceId, AuditOutcome.SUCCESS, metadata, ctx);
    }

    public void publish(AuditAction action, String resourceType, String resourceId,
                        AuditOutcome outcome, Map<String, String> metadata, TenantContext ctx) {
        var record = new AuditRecord(
                ctx.tenantId(),
                ctx.actor(),
                action,
                resourceType,
                resourceId,
                outcome,
                Instant.now(),
                ctx.correlationId(),
                metadata
        );
        auditPort.publish(record);
    }
}

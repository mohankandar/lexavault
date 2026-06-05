package com.lexavault.domain.audit;

import com.lexavault.domain.shared.ActorId;
import com.lexavault.domain.shared.CorrelationId;
import com.lexavault.domain.shared.TenantId;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;

/**
 * Value object defining what an audit event contains.
 * Metadata must never contain raw sensitive values.
 */
public record AuditRecord(
        TenantId tenantId,
        ActorId actor,
        AuditAction action,
        String resourceType,
        String resourceId,
        AuditOutcome outcome,
        Instant timestamp,
        CorrelationId correlationId,
        Map<String, String> metadata
) {
    public AuditRecord {
        Objects.requireNonNull(tenantId);
        Objects.requireNonNull(actor);
        Objects.requireNonNull(action);
        Objects.requireNonNull(resourceType);
        Objects.requireNonNull(outcome);
        Objects.requireNonNull(timestamp);
        Objects.requireNonNull(correlationId);
        metadata = metadata == null ? Map.of() : Map.copyOf(metadata);
    }
}

package com.lexavault.domain.event;

import com.lexavault.domain.shared.*;

import java.time.Instant;

/**
 * Package-related domain events.
 */
public final class PackageEvents {

    private PackageEvents() {}

    public record PackageRegistered(TenantId tenantId, PackageId packageId, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "PackageRegistered"; }
    }

    public record PackageSubmitted(TenantId tenantId, PackageId packageId, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
        @Override public String eventType() { return "PackageSubmitted"; }
    }
}

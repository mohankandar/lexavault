package com.lexavault.domain.event;

import com.lexavault.domain.shared.*;

import java.time.Instant;

public record PackageReceived(TenantId tenantId, PackageId packageId, CorrelationId correlationId, Instant occurredAt) implements DomainEvent {
    @Override public String eventType() { return "PackageReceived"; }
}

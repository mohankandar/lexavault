package com.lexavault.domain.event;

import com.lexavault.domain.shared.CorrelationId;
import com.lexavault.domain.shared.TenantId;

import java.time.Instant;

/**
 * Base interface for all domain events.
 */
public interface DomainEvent {

    String eventType();

    TenantId tenantId();

    CorrelationId correlationId();

    Instant occurredAt();
}

package com.lexavault.application.port.out;

import com.lexavault.domain.event.DomainEvent;

/**
 * Outbound port for publishing domain events.
 * V1 implementation uses in-process event dispatch.
 * Future versions may use outbox/broker.
 */
public interface DomainEventPublisher {

    void publish(DomainEvent event);
}

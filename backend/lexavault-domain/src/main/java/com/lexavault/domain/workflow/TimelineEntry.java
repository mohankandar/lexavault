package com.lexavault.domain.workflow;

import com.lexavault.domain.shared.ActorId;
import com.lexavault.domain.shared.CorrelationId;

import java.time.Instant;
import java.util.Objects;

/**
 * A single state transition record in the workflow timeline.
 */
public record TimelineEntry(
        String previousState,
        String newState,
        ActorId actor,
        String reason,
        CorrelationId correlationId,
        Instant timestamp
) {
    public TimelineEntry {
        Objects.requireNonNull(newState);
        Objects.requireNonNull(actor);
        Objects.requireNonNull(timestamp);
        // previousState may be null for initial creation
    }
}

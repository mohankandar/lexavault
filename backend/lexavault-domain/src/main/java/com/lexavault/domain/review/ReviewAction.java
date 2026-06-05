package com.lexavault.domain.review;

import com.lexavault.domain.shared.ActorId;
import com.lexavault.domain.shared.FindingId;

import java.time.Instant;
import java.util.Objects;

/**
 * A single action taken by a reviewer on a review task.
 */
public record ReviewAction(
        ReviewActionType actionType,
        FindingId findingId,
        ActorId reviewer,
        String reason,
        Instant performedAt
) {
    public ReviewAction {
        Objects.requireNonNull(actionType);
        Objects.requireNonNull(reviewer);
        Objects.requireNonNull(performedAt);
        // findingId may be null for non-finding-specific actions (e.g., APPROVE, ESCALATE)
    }

    public enum ReviewActionType {
        ACCEPT,
        REJECT,
        CORRECT,
        ADD_MANUAL,
        REPROCESS,
        APPROVE,
        ESCALATE
    }
}

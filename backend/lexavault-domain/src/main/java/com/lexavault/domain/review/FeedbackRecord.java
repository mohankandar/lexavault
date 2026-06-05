package com.lexavault.domain.review;

import com.lexavault.domain.finding.EntityType;
import com.lexavault.domain.shared.*;

import java.time.Instant;
import java.util.Objects;

/**
 * Captures reviewer feedback for future model evaluation/training preparation.
 */
public record FeedbackRecord(
        TenantId tenantId,
        DocumentId documentId,
        FindingId findingId,
        ReviewAction.ReviewActionType actionType,
        EntityType originalEntityType,
        EntityType correctedEntityType,
        String reviewerComment,
        ActorId reviewer,
        Instant capturedAt
) {
    public FeedbackRecord {
        Objects.requireNonNull(tenantId);
        Objects.requireNonNull(documentId);
        Objects.requireNonNull(findingId);
        Objects.requireNonNull(actionType);
        Objects.requireNonNull(reviewer);
        Objects.requireNonNull(capturedAt);
    }
}

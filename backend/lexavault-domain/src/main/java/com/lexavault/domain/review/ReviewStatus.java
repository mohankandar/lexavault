package com.lexavault.domain.review;

public enum ReviewStatus {
    QUEUED,
    ASSIGNED,
    IN_REVIEW,
    CORRECTED,
    REPROCESS_REQUESTED,
    APPROVED,
    REJECTED,
    COMPLETED,
    CANCELLED;

    public boolean isTerminal() {
        return this == COMPLETED || this == CANCELLED;
    }
}

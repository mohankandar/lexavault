package com.lexavault.domain.document;

public enum DocumentStatus {
    REGISTERED,
    ORIGINAL_STORED,
    TEXT_EXTRACTION_PENDING,
    TEXT_EXTRACTION_COMPLETED,
    DETECTION_PENDING,
    DETECTION_COMPLETED,
    POLICY_EVALUATED,
    REDACTION_PENDING,
    REDACTION_COMPLETED,
    REVIEW_REQUIRED,
    REVIEW_COMPLETED,
    VAULT_REGISTERED,
    READY_FOR_ACCESS,
    FAILED,
    CANCELLED;

    public boolean isTerminal() {
        return this == READY_FOR_ACCESS || this == FAILED || this == CANCELLED;
    }
}

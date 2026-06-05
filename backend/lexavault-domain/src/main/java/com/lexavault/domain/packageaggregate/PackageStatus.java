package com.lexavault.domain.packageaggregate;

public enum PackageStatus {
    RECEIVED,
    REGISTERING,
    PROCESSING,
    REVIEW_REQUIRED,
    COMPLETED,
    FAILED,
    CANCELLED;

    public boolean isTerminal() {
        return this == COMPLETED || this == FAILED || this == CANCELLED;
    }
}

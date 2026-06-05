package com.lexavault.domain.vault;

import java.time.Duration;
import java.util.Objects;

/**
 * Retention configuration for artifacts.
 */
public record RetentionPolicy(Duration retentionDuration, RetentionAction actionOnExpiry, boolean legalHold) {

    public RetentionPolicy {
        Objects.requireNonNull(retentionDuration);
        Objects.requireNonNull(actionOnExpiry);
    }

    public enum RetentionAction {
        DELETE,
        ARCHIVE,
        QUARANTINE
    }

    public boolean isIndefinite() {
        return retentionDuration.isZero() || retentionDuration.isNegative();
    }

    public boolean isUnderLegalHold() {
        return legalHold;
    }
}

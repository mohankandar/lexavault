package com.lexavault.domain.finding;

import java.util.Objects;

/**
 * Structured evidence supporting a finding or AI decision.
 */
public record EvidenceRecord(String source, String explanation, String metadata) {

    public EvidenceRecord {
        Objects.requireNonNull(source, "Evidence source must not be null");
    }

    public static EvidenceRecord of(String source, String explanation) {
        return new EvidenceRecord(source, explanation, null);
    }

    public static EvidenceRecord withMetadata(String source, String explanation, String metadata) {
        return new EvidenceRecord(source, explanation, metadata);
    }
}

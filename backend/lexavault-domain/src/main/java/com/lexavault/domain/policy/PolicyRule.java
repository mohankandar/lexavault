package com.lexavault.domain.policy;

import com.lexavault.domain.finding.EntityType;

import java.util.Objects;

/**
 * A single rule within a policy version. Deterministic: entity type + confidence threshold = action.
 */
public record PolicyRule(
        EntityType entityType,
        double confidenceThreshold,
        PolicyDecision action
) {
    public PolicyRule {
        Objects.requireNonNull(entityType, "EntityType must not be null");
        if (confidenceThreshold < 0.0 || confidenceThreshold > 1.0) {
            throw new IllegalArgumentException("Confidence threshold must be between 0.0 and 1.0");
        }
        Objects.requireNonNull(action, "Action must not be null");
    }

    /**
     * Returns true if this rule applies to the given entity type and confidence.
     */
    public boolean appliesTo(EntityType type, double confidence) {
        return this.entityType == type && confidence >= this.confidenceThreshold;
    }
}

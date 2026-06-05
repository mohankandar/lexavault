package com.lexavault.domain.policy;

import com.lexavault.domain.finding.EntityType;
import com.lexavault.domain.shared.ActorId;
import com.lexavault.domain.shared.Confidence;
import com.lexavault.domain.shared.PolicyVersionId;

import java.time.Instant;
import java.util.*;

/**
 * An immutable version of a tenant policy containing a set of rules.
 */
public class PolicyVersion {

    private final PolicyVersionId id;
    private final int versionNumber;
    private final List<PolicyRule> rules;
    private final ActorId author;
    private final Instant createdAt;
    private boolean active;

    public PolicyVersion(PolicyVersionId id, int versionNumber, List<PolicyRule> rules,
                         ActorId author, Instant createdAt, boolean active) {
        this.id = Objects.requireNonNull(id);
        this.versionNumber = versionNumber;
        this.rules = List.copyOf(Objects.requireNonNull(rules));
        this.author = Objects.requireNonNull(author);
        this.createdAt = Objects.requireNonNull(createdAt);
        this.active = active;
    }

    /**
     * Evaluate a finding and return the policy decision.
     * Deterministic: same input always returns same output.
     * Rules are evaluated in order; first matching rule wins.
     * If no rule matches, default is REVIEW_REQUIRED.
     */
    public PolicyDecision evaluate(EntityType entityType, Confidence confidence) {
        for (PolicyRule rule : rules) {
            if (rule.appliesTo(entityType, confidence.value())) {
                return rule.action();
            }
        }
        return PolicyDecision.REVIEW_REQUIRED;
    }

    public List<PolicyRule> getApplicableRules(EntityType entityType) {
        return rules.stream()
                .filter(r -> r.entityType() == entityType)
                .toList();
    }

    public void activate() { this.active = true; }
    public void deactivate() { this.active = false; }

    public PolicyVersionId getId() { return id; }
    public int getVersionNumber() { return versionNumber; }
    public List<PolicyRule> getRules() { return rules; }
    public ActorId getAuthor() { return author; }
    public Instant getCreatedAt() { return createdAt; }
    public boolean isActive() { return active; }
}

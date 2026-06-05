package com.lexavault.domain.policy;

import com.lexavault.domain.finding.EntityType;
import com.lexavault.domain.shared.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class PolicyEvaluationTest {

    private static final TenantId TENANT = TenantId.generate();
    private static final ActorId AUTHOR = ActorId.of("admin");

    @Test
    void evaluate_returnsRedactForHighConfidenceSsn() {
        var policy = Policy.create(TENANT, "Mortgage Policy");
        var version = policy.createVersion(List.of(
                new PolicyRule(EntityType.SSN, 0.8, PolicyDecision.REDACT),
                new PolicyRule(EntityType.SSN, 0.5, PolicyDecision.REVIEW_REQUIRED),
                new PolicyRule(EntityType.EMAIL, 0.7, PolicyDecision.MASK)
        ), AUTHOR);
        policy.activateVersion(version.getId(), AUTHOR);

        var active = policy.getActiveVersion().orElseThrow();
        var decision = active.evaluate(EntityType.SSN, Confidence.of(0.9));

        assertThat(decision).isEqualTo(PolicyDecision.REDACT);
    }

    @Test
    void evaluate_returnsReviewForMediumConfidenceSsn() {
        var policy = Policy.create(TENANT, "Mortgage Policy");
        var version = policy.createVersion(List.of(
                new PolicyRule(EntityType.SSN, 0.8, PolicyDecision.REDACT),
                new PolicyRule(EntityType.SSN, 0.5, PolicyDecision.REVIEW_REQUIRED)
        ), AUTHOR);
        policy.activateVersion(version.getId(), AUTHOR);

        var active = policy.getActiveVersion().orElseThrow();
        var decision = active.evaluate(EntityType.SSN, Confidence.of(0.6));

        assertThat(decision).isEqualTo(PolicyDecision.REVIEW_REQUIRED);
    }

    @Test
    void evaluate_returnsDefaultReviewWhenNoRuleMatches() {
        var policy = Policy.create(TENANT, "Mortgage Policy");
        var version = policy.createVersion(List.of(
                new PolicyRule(EntityType.SSN, 0.8, PolicyDecision.REDACT)
        ), AUTHOR);
        policy.activateVersion(version.getId(), AUTHOR);

        var active = policy.getActiveVersion().orElseThrow();
        var decision = active.evaluate(EntityType.PHONE, Confidence.of(0.9));

        assertThat(decision).isEqualTo(PolicyDecision.REVIEW_REQUIRED);
    }

    @Test
    void evaluate_isDeterministic() {
        var policy = Policy.create(TENANT, "Mortgage Policy");
        var version = policy.createVersion(List.of(
                new PolicyRule(EntityType.SSN, 0.8, PolicyDecision.REDACT),
                new PolicyRule(EntityType.EMAIL, 0.7, PolicyDecision.MASK)
        ), AUTHOR);
        policy.activateVersion(version.getId(), AUTHOR);

        var active = policy.getActiveVersion().orElseThrow();

        // Same input always gives same output
        for (int i = 0; i < 100; i++) {
            assertThat(active.evaluate(EntityType.SSN, Confidence.of(0.9)))
                    .isEqualTo(PolicyDecision.REDACT);
            assertThat(active.evaluate(EntityType.EMAIL, Confidence.of(0.8)))
                    .isEqualTo(PolicyDecision.MASK);
        }
    }

    @Test
    void activateVersion_deactivatesPrevious() {
        var policy = Policy.create(TENANT, "Test Policy");
        var v1 = policy.createVersion(List.of(
                new PolicyRule(EntityType.SSN, 0.8, PolicyDecision.REDACT)
        ), AUTHOR);
        policy.activateVersion(v1.getId(), AUTHOR);

        var v2 = policy.createVersion(List.of(
                new PolicyRule(EntityType.SSN, 0.5, PolicyDecision.REDACT)
        ), AUTHOR);
        policy.activateVersion(v2.getId(), AUTHOR);

        assertThat(v1.isActive()).isFalse();
        assertThat(v2.isActive()).isTrue();
        assertThat(policy.getActiveVersion().orElseThrow().getId()).isEqualTo(v2.getId());
    }
}

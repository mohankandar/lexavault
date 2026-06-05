package com.lexavault.domain.policy;

import com.lexavault.domain.finding.Finding;
import com.lexavault.domain.shared.PolicyVersionId;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

/**
 * Domain service that evaluates tenant policy against a set of findings.
 * Deterministic: same policy version + same findings = same decisions.
 * Pure Java. No repositories, no Spring, no IDP.
 */
public final class PolicyEvaluator {

    private PolicyEvaluator() {}

    /**
     * Evaluate all findings against the given policy version.
     * Returns one PolicyDecisionRecord per finding.
     */
    public static List<PolicyDecisionRecord> evaluate(PolicyVersion policyVersion, List<Finding> findings) {
        Objects.requireNonNull(policyVersion, "PolicyVersion must not be null");
        Objects.requireNonNull(findings, "Findings must not be null");

        PolicyVersionId versionId = policyVersion.getId();
        Instant now = Instant.now();

        return findings.stream()
                .map(finding -> {
                    PolicyDecision decision = policyVersion.evaluate(
                            finding.getEntityType(), finding.getConfidence());
                    return new PolicyDecisionRecord(
                            finding.getTenantId(),
                            finding.getId(),
                            finding.getDocumentId(),
                            versionId,
                            decision,
                            now
                    );
                })
                .toList();
    }
}

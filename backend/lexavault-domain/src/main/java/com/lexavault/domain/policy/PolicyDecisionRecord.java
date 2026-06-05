package com.lexavault.domain.policy;

import com.lexavault.domain.shared.*;

import java.time.Instant;
import java.util.Objects;

/**
 * Records a policy decision made for a specific finding.
 */
public record PolicyDecisionRecord(
        TenantId tenantId,
        FindingId findingId,
        DocumentId documentId,
        PolicyVersionId policyVersionId,
        PolicyDecision decision,
        Instant evaluatedAt
) {
    public PolicyDecisionRecord {
        Objects.requireNonNull(tenantId);
        Objects.requireNonNull(findingId);
        Objects.requireNonNull(documentId);
        Objects.requireNonNull(policyVersionId);
        Objects.requireNonNull(decision);
        Objects.requireNonNull(evaluatedAt);
    }
}

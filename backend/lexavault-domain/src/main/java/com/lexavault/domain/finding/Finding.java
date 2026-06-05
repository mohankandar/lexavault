package com.lexavault.domain.finding;

import com.lexavault.domain.policy.PolicyDecision;
import com.lexavault.domain.shared.*;

import java.time.Instant;
import java.util.*;

/**
 * A detected sensitive data occurrence within a document.
 */
public class Finding {

    private final FindingId id;
    private final TenantId tenantId;
    private final DocumentId documentId;
    private final FindingLocation location;
    private final DetectorSource source;
    private final Instant detectedAt;

    private EntityType entityType;
    private Confidence confidence;
    private FindingStatus status;
    private PolicyDecision policyDecision;
    private PolicyVersionId policyVersionId;
    private final List<EvidenceRecord> evidence;
    private String explanation;

    private Finding(FindingId id, TenantId tenantId, DocumentId documentId,
                    EntityType entityType, FindingLocation location,
                    Confidence confidence, DetectorSource source, Instant detectedAt) {
        this.id = Objects.requireNonNull(id);
        this.tenantId = Objects.requireNonNull(tenantId);
        this.documentId = Objects.requireNonNull(documentId);
        this.entityType = Objects.requireNonNull(entityType);
        this.location = Objects.requireNonNull(location);
        this.confidence = Objects.requireNonNull(confidence);
        this.source = Objects.requireNonNull(source);
        this.detectedAt = Objects.requireNonNull(detectedAt);
        this.status = FindingStatus.DETECTED;
        this.evidence = new ArrayList<>();
    }

    public static Finding create(TenantId tenantId, DocumentId documentId,
                                 EntityType entityType, FindingLocation location,
                                 Confidence confidence, DetectorSource source) {
        return new Finding(FindingId.generate(), tenantId, documentId,
                entityType, location, confidence, source, Instant.now());
    }

    public static Finding reconstitute(FindingId id, TenantId tenantId, DocumentId documentId,
                                       EntityType entityType, FindingLocation location,
                                       Confidence confidence, DetectorSource source,
                                       Instant detectedAt, FindingStatus status,
                                       PolicyDecision policyDecision, PolicyVersionId policyVersionId,
                                       List<EvidenceRecord> evidence, String explanation) {
        var f = new Finding(id, tenantId, documentId, entityType, location, confidence, source, detectedAt);
        f.status = status;
        f.policyDecision = policyDecision;
        f.policyVersionId = policyVersionId;
        f.evidence.addAll(evidence);
        f.explanation = explanation;
        return f;
    }

    // --- Lifecycle ---

    public void validate(Confidence updatedConfidence) {
        this.confidence = Objects.requireNonNull(updatedConfidence);
        this.status = FindingStatus.VALIDATED;
    }

    public void reject(ActorId reviewer, String reason) {
        Objects.requireNonNull(reviewer);
        this.status = FindingStatus.REJECTED;
    }

    public void suppress(String reason) {
        this.status = FindingStatus.SUPPRESSED;
    }

    public void correctEntityType(EntityType correctedType, ActorId reviewer) {
        Objects.requireNonNull(correctedType);
        Objects.requireNonNull(reviewer);
        this.entityType = correctedType;
    }

    // --- AI enrichment ---

    public void addEvidence(EvidenceRecord record) {
        Objects.requireNonNull(record);
        evidence.add(record);
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    // --- Policy ---

    public void applyPolicyDecision(PolicyDecision decision, PolicyVersionId policyVersionId) {
        this.policyDecision = Objects.requireNonNull(decision);
        this.policyVersionId = Objects.requireNonNull(policyVersionId);
    }

    // --- Queries ---

    public FindingId getId() { return id; }
    public TenantId getTenantId() { return tenantId; }
    public DocumentId getDocumentId() { return documentId; }
    public EntityType getEntityType() { return entityType; }
    public FindingLocation getLocation() { return location; }
    public Confidence getConfidence() { return confidence; }
    public DetectorSource getSource() { return source; }
    public Instant getDetectedAt() { return detectedAt; }
    public FindingStatus getStatus() { return status; }
    public Optional<PolicyDecision> getPolicyDecision() { return Optional.ofNullable(policyDecision); }
    public Optional<PolicyVersionId> getPolicyVersionId() { return Optional.ofNullable(policyVersionId); }
    public List<EvidenceRecord> getEvidence() { return Collections.unmodifiableList(evidence); }
    public Optional<String> getExplanation() { return Optional.ofNullable(explanation); }

    public boolean requiresReview() {
        return policyDecision == PolicyDecision.REVIEW_REQUIRED
                || confidence.isBelow(0.7);
    }
}

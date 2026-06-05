package com.lexavault.domain.document;

import com.lexavault.domain.shared.*;

import java.time.Instant;
import java.util.*;

/**
 * Entity representing a single uploaded document within a package.
 */
public class Document {

    private final DocumentId id;
    private final TenantId tenantId;
    private final PackageId packageId;
    private final FileName fileName;
    private final MimeType mimeType;
    private final ActorId uploadedBy;
    private final Instant uploadedAt;

    private DocumentStatus status;
    private DocumentType documentType;
    private Confidence classificationConfidence;
    private ArtifactId originalArtifactId;
    private ArtifactId redactedArtifactId;
    private final List<Page> pages;

    private Document(DocumentId id, TenantId tenantId, PackageId packageId,
                     FileName fileName, MimeType mimeType, ActorId uploadedBy, Instant uploadedAt) {
        this.id = Objects.requireNonNull(id);
        this.tenantId = Objects.requireNonNull(tenantId);
        this.packageId = Objects.requireNonNull(packageId);
        this.fileName = Objects.requireNonNull(fileName);
        this.mimeType = Objects.requireNonNull(mimeType);
        this.uploadedBy = Objects.requireNonNull(uploadedBy);
        this.uploadedAt = Objects.requireNonNull(uploadedAt);
        this.status = DocumentStatus.REGISTERED;
        this.pages = new ArrayList<>();
    }

    public static Document create(TenantId tenantId, PackageId packageId,
                                  FileName fileName, MimeType mimeType, ActorId uploadedBy) {
        return new Document(DocumentId.generate(), tenantId, packageId,
                fileName, mimeType, uploadedBy, Instant.now());
    }

    public static Document reconstitute(DocumentId id, TenantId tenantId, PackageId packageId,
                                        FileName fileName, MimeType mimeType, ActorId uploadedBy,
                                        Instant uploadedAt, DocumentStatus status,
                                        DocumentType documentType, Confidence classificationConfidence,
                                        ArtifactId originalArtifactId, ArtifactId redactedArtifactId,
                                        List<Page> pages) {
        var doc = new Document(id, tenantId, packageId, fileName, mimeType, uploadedBy, uploadedAt);
        doc.status = Objects.requireNonNull(status);
        doc.documentType = documentType;
        doc.classificationConfidence = classificationConfidence;
        doc.originalArtifactId = originalArtifactId;
        doc.redactedArtifactId = redactedArtifactId;
        doc.pages.addAll(pages);
        return doc;
    }

    // --- State transitions ---

    public void markOriginalStored(ArtifactId artifactId) {
        Objects.requireNonNull(artifactId);
        requireStatus(DocumentStatus.REGISTERED);
        this.originalArtifactId = artifactId;
        this.status = DocumentStatus.ORIGINAL_STORED;
    }

    public void markTextExtractionPending() {
        requireStatus(DocumentStatus.ORIGINAL_STORED);
        this.status = DocumentStatus.TEXT_EXTRACTION_PENDING;
    }

    public void markTextExtractionCompleted() {
        requireStatus(DocumentStatus.TEXT_EXTRACTION_PENDING);
        this.status = DocumentStatus.TEXT_EXTRACTION_COMPLETED;
    }

    public void markDetectionPending() {
        requireStatus(DocumentStatus.TEXT_EXTRACTION_COMPLETED);
        this.status = DocumentStatus.DETECTION_PENDING;
    }

    public void markDetectionCompleted() {
        requireStatus(DocumentStatus.DETECTION_PENDING);
        this.status = DocumentStatus.DETECTION_COMPLETED;
    }

    public void markPolicyEvaluated() {
        requireStatus(DocumentStatus.DETECTION_COMPLETED);
        this.status = DocumentStatus.POLICY_EVALUATED;
    }

    public void markRedactionPending() {
        requireStatus(DocumentStatus.POLICY_EVALUATED);
        this.status = DocumentStatus.REDACTION_PENDING;
    }

    public void markRedactionCompleted(ArtifactId redactedArtifactId) {
        Objects.requireNonNull(redactedArtifactId);
        requireStatus(DocumentStatus.REDACTION_PENDING);
        this.redactedArtifactId = redactedArtifactId;
        this.status = DocumentStatus.REDACTION_COMPLETED;
    }

    public void markReviewRequired(String reason) {
        Objects.requireNonNull(reason);
        // Review can be triggered from multiple states
        if (status.isTerminal()) {
            throw new InvalidStateTransitionException("Document", status.name(), DocumentStatus.REVIEW_REQUIRED.name());
        }
        this.status = DocumentStatus.REVIEW_REQUIRED;
    }

    public void markReviewCompleted() {
        requireStatus(DocumentStatus.REVIEW_REQUIRED);
        this.status = DocumentStatus.REVIEW_COMPLETED;
    }

    public void markVaultRegistered() {
        if (status != DocumentStatus.REDACTION_COMPLETED && status != DocumentStatus.REVIEW_COMPLETED) {
            throw new InvalidStateTransitionException("Document", status.name(), DocumentStatus.VAULT_REGISTERED.name());
        }
        this.status = DocumentStatus.VAULT_REGISTERED;
    }

    public void markReadyForAccess() {
        requireStatus(DocumentStatus.VAULT_REGISTERED);
        this.status = DocumentStatus.READY_FOR_ACCESS;
    }

    public void markFailed(String reason) {
        Objects.requireNonNull(reason);
        if (status.isTerminal()) {
            throw new InvalidStateTransitionException("Document", status.name(), DocumentStatus.FAILED.name());
        }
        this.status = DocumentStatus.FAILED;
    }

    public void cancel(ActorId actor, String reason) {
        Objects.requireNonNull(actor);
        Objects.requireNonNull(reason);
        if (status.isTerminal()) {
            throw new InvalidStateTransitionException("Document", status.name(), DocumentStatus.CANCELLED.name());
        }
        this.status = DocumentStatus.CANCELLED;
    }

    // --- Classification ---

    public void classify(DocumentType documentType, Confidence confidence) {
        this.documentType = Objects.requireNonNull(documentType);
        this.classificationConfidence = Objects.requireNonNull(confidence);
    }

    // --- Page management ---

    public void addPage(Page page) {
        Objects.requireNonNull(page);
        pages.add(page);
    }

    // --- Queries ---

    public DocumentId getId() { return id; }
    public TenantId getTenantId() { return tenantId; }
    public PackageId getPackageId() { return packageId; }
    public FileName getFileName() { return fileName; }
    public MimeType getMimeType() { return mimeType; }
    public ActorId getUploadedBy() { return uploadedBy; }
    public Instant getUploadedAt() { return uploadedAt; }
    public DocumentStatus getStatus() { return status; }
    public Optional<DocumentType> getDocumentType() { return Optional.ofNullable(documentType); }
    public Optional<Confidence> getClassificationConfidence() { return Optional.ofNullable(classificationConfidence); }
    public Optional<ArtifactId> getOriginalArtifactId() { return Optional.ofNullable(originalArtifactId); }
    public Optional<ArtifactId> getRedactedArtifactId() { return Optional.ofNullable(redactedArtifactId); }
    public List<Page> getPages() { return Collections.unmodifiableList(pages); }

    public boolean requiresReview() { return status == DocumentStatus.REVIEW_REQUIRED; }
    public boolean isTerminal() { return status.isTerminal(); }

    // --- Internal ---

    private void requireStatus(DocumentStatus expected) {
        if (this.status != expected) {
            throw new InvalidStateTransitionException("Document", this.status.name(), "expected " + expected.name());
        }
    }
}

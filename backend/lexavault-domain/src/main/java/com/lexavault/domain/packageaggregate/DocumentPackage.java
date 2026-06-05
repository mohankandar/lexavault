package com.lexavault.domain.packageaggregate;

import com.lexavault.domain.shared.*;
import com.lexavault.domain.workflow.WorkflowStateMachine;

import java.time.Instant;
import java.util.*;

/**
 * Root aggregate for a collection of documents being processed.
 * Owns lifecycle, status transitions, and tenant ownership.
 */
public class DocumentPackage {

    private final PackageId id;
    private final TenantId tenantId;
    private final PackageType packageType;
    private final PackageMetadata metadata;
    private final ActorId createdBy;
    private final Instant createdAt;

    private PackageStatus status;
    private final List<DocumentId> documentIds;

    private DocumentPackage(PackageId id, TenantId tenantId, PackageType packageType,
                            PackageMetadata metadata, ActorId createdBy, Instant createdAt) {
        this.id = Objects.requireNonNull(id);
        this.tenantId = Objects.requireNonNull(tenantId);
        this.packageType = Objects.requireNonNull(packageType);
        this.metadata = Objects.requireNonNull(metadata);
        this.createdBy = Objects.requireNonNull(createdBy);
        this.createdAt = Objects.requireNonNull(createdAt);
        this.status = PackageStatus.RECEIVED;
        this.documentIds = new ArrayList<>();
    }

    public static DocumentPackage create(TenantId tenantId, PackageType packageType,
                                         PackageMetadata metadata, ActorId createdBy) {
        return new DocumentPackage(
                PackageId.generate(), tenantId, packageType, metadata, createdBy, Instant.now());
    }

    /**
     * Reconstitution constructor for persistence adapters.
     */
    public static DocumentPackage reconstitute(PackageId id, TenantId tenantId, PackageType packageType,
                                               PackageMetadata metadata, ActorId createdBy,
                                               Instant createdAt, PackageStatus status,
                                               List<DocumentId> documentIds) {
        var pkg = new DocumentPackage(id, tenantId, packageType, metadata, createdBy, createdAt);
        pkg.status = Objects.requireNonNull(status);
        pkg.documentIds.addAll(documentIds);
        return pkg;
    }

    // --- State transitions (validated via WorkflowStateMachine) ---

    public void submit(ActorId actor) {
        Objects.requireNonNull(actor);
        transition(PackageStatus.PROCESSING);
    }

    public void markProcessing() {
        transition(PackageStatus.PROCESSING);
    }

    public void markReviewRequired() {
        transition(PackageStatus.REVIEW_REQUIRED);
    }

    public void markCompleted() {
        transition(PackageStatus.COMPLETED);
    }

    public void markFailed(String reason) {
        Objects.requireNonNull(reason, "Failure reason must not be null");
        transition(PackageStatus.FAILED);
    }

    public void cancel(ActorId actor, String reason) {
        Objects.requireNonNull(actor);
        Objects.requireNonNull(reason);
        transition(PackageStatus.CANCELLED);
    }

    // --- Document management ---

    public void addDocument(DocumentId documentId) {
        Objects.requireNonNull(documentId);
        if (!documentIds.contains(documentId)) {
            documentIds.add(documentId);
        }
    }

    // --- Queries ---

    public PackageId getId() {
        return id;
    }

    public TenantId getTenantId() {
        return tenantId;
    }

    public PackageType getPackageType() {
        return packageType;
    }

    public PackageMetadata getMetadata() {
        return metadata;
    }

    public ActorId getCreatedBy() {
        return createdBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public PackageStatus getStatus() {
        return status;
    }

    public List<DocumentId> getDocumentIds() {
        return Collections.unmodifiableList(documentIds);
    }

    public boolean isTerminal() {
        return status.isTerminal();
    }

    public int documentCount() {
        return documentIds.size();
    }

    // --- Internal ---

    private void transition(PackageStatus target) {
        WorkflowStateMachine.validateTransition(this.status, target);
        this.status = target;
    }
}

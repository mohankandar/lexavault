package com.lexavault.domain.review;

import com.lexavault.domain.shared.*;
import com.lexavault.domain.workflow.WorkflowStateMachine;

import java.time.Instant;
import java.util.*;

/**
 * A human review task for a document requiring review.
 */
public class ReviewTask {

    private final ReviewTaskId id;
    private final TenantId tenantId;
    private final DocumentId documentId;
    private final PackageId packageId;
    private final String reason;
    private final Instant createdAt;

    private ReviewStatus status;
    private ActorId assignedReviewer;
    private final List<ReviewAction> actions;

    private ReviewTask(ReviewTaskId id, TenantId tenantId, DocumentId documentId,
                       PackageId packageId, String reason, Instant createdAt) {
        this.id = Objects.requireNonNull(id);
        this.tenantId = Objects.requireNonNull(tenantId);
        this.documentId = Objects.requireNonNull(documentId);
        this.packageId = Objects.requireNonNull(packageId);
        this.reason = Objects.requireNonNull(reason);
        this.createdAt = Objects.requireNonNull(createdAt);
        this.status = ReviewStatus.QUEUED;
        this.actions = new ArrayList<>();
    }

    public static ReviewTask create(TenantId tenantId, DocumentId documentId,
                                    PackageId packageId, String reason) {
        return new ReviewTask(ReviewTaskId.generate(), tenantId, documentId, packageId, reason, Instant.now());
    }

    public static ReviewTask reconstitute(ReviewTaskId id, TenantId tenantId, DocumentId documentId,
                                          PackageId packageId, String reason, Instant createdAt,
                                          ReviewStatus status, ActorId assignedReviewer,
                                          List<ReviewAction> actions) {
        var task = new ReviewTask(id, tenantId, documentId, packageId, reason, createdAt);
        task.status = status;
        task.assignedReviewer = assignedReviewer;
        task.actions.addAll(actions);
        return task;
    }

    // --- Lifecycle (validated via WorkflowStateMachine) ---

    public void assign(ActorId reviewer) {
        Objects.requireNonNull(reviewer);
        transition(ReviewStatus.ASSIGNED);
        this.assignedReviewer = reviewer;
    }

    public void startReview() {
        transition(ReviewStatus.IN_REVIEW);
    }

    public void recordAction(ReviewAction action) {
        Objects.requireNonNull(action);
        if (status.isTerminal()) {
            throw new DomainException("Cannot record action on a terminal review task: " + status);
        }
        actions.add(action);
    }

    public void approve(ActorId reviewer) {
        Objects.requireNonNull(reviewer);
        transition(ReviewStatus.APPROVED);
    }

    public void requestReprocess(ActorId reviewer, String reason) {
        Objects.requireNonNull(reviewer);
        Objects.requireNonNull(reason);
        transition(ReviewStatus.REPROCESS_REQUESTED);
    }

    public void complete() {
        transition(ReviewStatus.COMPLETED);
    }

    public void cancel(ActorId actor, String reason) {
        Objects.requireNonNull(actor);
        Objects.requireNonNull(reason);
        transition(ReviewStatus.CANCELLED);
    }

    private void transition(ReviewStatus target) {
        WorkflowStateMachine.validateTransition(this.status, target);
        this.status = target;
    }

    // --- Queries ---

    public ReviewTaskId getId() { return id; }
    public TenantId getTenantId() { return tenantId; }
    public DocumentId getDocumentId() { return documentId; }
    public PackageId getPackageId() { return packageId; }
    public String getReason() { return reason; }
    public Instant getCreatedAt() { return createdAt; }
    public ReviewStatus getStatus() { return status; }
    public Optional<ActorId> getAssignedReviewer() { return Optional.ofNullable(assignedReviewer); }
    public List<ReviewAction> getActions() { return Collections.unmodifiableList(actions); }
    public boolean isComplete() { return status.isTerminal(); }
}

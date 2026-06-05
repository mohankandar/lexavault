package com.lexavault.domain.vault;

import com.lexavault.domain.shared.*;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;
import java.util.Optional;

/**
 * Access request for original/elevated artifact access.
 */
public class AccessRequest {

    private final AccessRequestId id;
    private final TenantId tenantId;
    private final ActorId requester;
    private final ArtifactId artifactId;
    private final String justification;
    private final Instant requestedAt;

    private AccessRequestStatus status;
    private ActorId decidedBy;
    private String denialReason;
    private Instant decidedAt;
    private Instant expiresAt;

    private AccessRequest(AccessRequestId id, TenantId tenantId, ActorId requester, ArtifactId artifactId,
                          String justification, Instant requestedAt) {
        this.id = Objects.requireNonNull(id);
        this.tenantId = Objects.requireNonNull(tenantId);
        this.requester = Objects.requireNonNull(requester);
        this.artifactId = Objects.requireNonNull(artifactId);
        this.justification = Objects.requireNonNull(justification);
        this.requestedAt = Objects.requireNonNull(requestedAt);
        this.status = AccessRequestStatus.REQUESTED;
    }

    public static AccessRequest create(TenantId tenantId, ActorId requester,
                                       ArtifactId artifactId, String justification) {
        return new AccessRequest(AccessRequestId.generate(), tenantId, requester, artifactId, justification, Instant.now());
    }

    public static AccessRequest reconstitute(AccessRequestId id, TenantId tenantId, ActorId requester,
                                             ArtifactId artifactId, String justification, Instant requestedAt,
                                             AccessRequestStatus status, ActorId decidedBy,
                                             String denialReason, Instant decidedAt, Instant expiresAt) {
        var req = new AccessRequest(id, tenantId, requester, artifactId, justification, requestedAt);
        req.status = status;
        req.decidedBy = decidedBy;
        req.denialReason = denialReason;
        req.decidedAt = decidedAt;
        req.expiresAt = expiresAt;
        return req;
    }

    // --- Lifecycle ---

    public void approve(ActorId approver, Duration accessDuration) {
        Objects.requireNonNull(approver);
        Objects.requireNonNull(accessDuration);
        if (status != AccessRequestStatus.REQUESTED) {
            throw new DomainException("Can only approve a REQUESTED access request, current: " + status);
        }
        this.status = AccessRequestStatus.APPROVED;
        this.decidedBy = approver;
        this.decidedAt = Instant.now();
        this.expiresAt = Instant.now().plus(accessDuration);
    }

    public void deny(ActorId denier, String reason) {
        Objects.requireNonNull(denier);
        Objects.requireNonNull(reason);
        if (status != AccessRequestStatus.REQUESTED) {
            throw new DomainException("Can only deny a REQUESTED access request, current: " + status);
        }
        this.status = AccessRequestStatus.DENIED;
        this.decidedBy = denier;
        this.denialReason = reason;
        this.decidedAt = Instant.now();
    }

    public void expire() {
        if (status != AccessRequestStatus.APPROVED) {
            throw new DomainException("Can only expire an APPROVED access request, current: " + status);
        }
        this.status = AccessRequestStatus.EXPIRED;
    }

    public void cancel(ActorId actor) {
        if (status != AccessRequestStatus.REQUESTED) {
            throw new DomainException("Can only cancel a REQUESTED access request, current: " + status);
        }
        this.status = AccessRequestStatus.CANCELLED;
    }

    // --- Queries ---

    public boolean isActive() {
        return status == AccessRequestStatus.APPROVED && !isExpired();
    }

    public boolean isExpired() {
        return expiresAt != null && Instant.now().isAfter(expiresAt);
    }

    public AccessRequestId getId() { return id; }
    public TenantId getTenantId() { return tenantId; }
    public ActorId getRequester() { return requester; }
    public ArtifactId getArtifactId() { return artifactId; }
    public String getJustification() { return justification; }
    public Instant getRequestedAt() { return requestedAt; }
    public AccessRequestStatus getStatus() { return status; }
    public Optional<ActorId> getDecidedBy() { return Optional.ofNullable(decidedBy); }
    public Optional<String> getDenialReason() { return Optional.ofNullable(denialReason); }
    public Optional<Instant> getDecidedAt() { return Optional.ofNullable(decidedAt); }
    public Optional<Instant> getExpiresAt() { return Optional.ofNullable(expiresAt); }
}

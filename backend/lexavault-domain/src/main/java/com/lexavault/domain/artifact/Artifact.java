package com.lexavault.domain.artifact;

import com.lexavault.domain.shared.*;

import java.time.Instant;
import java.util.Objects;

/**
 * Represents a stored file/object (original PDF, redacted PDF, extracted text, etc.).
 */
public class Artifact {

    private final ArtifactId id;
    private final TenantId tenantId;
    private final PackageId packageId;
    private final DocumentId documentId;
    private final ArtifactType type;
    private final ArtifactStorageReference storageReference;
    private final ActorId createdBy;
    private final Instant createdAt;

    private ArtifactStatus status;

    private Artifact(ArtifactId id, TenantId tenantId, PackageId packageId, DocumentId documentId,
                     ArtifactType type, ArtifactStorageReference storageReference,
                     ActorId createdBy, Instant createdAt) {
        this.id = Objects.requireNonNull(id);
        this.tenantId = Objects.requireNonNull(tenantId);
        this.packageId = Objects.requireNonNull(packageId);
        this.documentId = Objects.requireNonNull(documentId);
        this.type = Objects.requireNonNull(type);
        this.storageReference = Objects.requireNonNull(storageReference);
        this.createdBy = Objects.requireNonNull(createdBy);
        this.createdAt = Objects.requireNonNull(createdAt);
        this.status = ArtifactStatus.STORED;
    }

    public static Artifact create(TenantId tenantId, PackageId packageId, DocumentId documentId,
                                  ArtifactType type, ArtifactStorageReference storageRef,
                                  ActorId createdBy) {
        return new Artifact(ArtifactId.generate(), tenantId, packageId, documentId,
                type, storageRef, createdBy, Instant.now());
    }

    public static Artifact reconstitute(ArtifactId id, TenantId tenantId, PackageId packageId,
                                        DocumentId documentId, ArtifactType type,
                                        ArtifactStorageReference storageRef, ActorId createdBy,
                                        Instant createdAt, ArtifactStatus status) {
        var artifact = new Artifact(id, tenantId, packageId, documentId, type, storageRef, createdBy, createdAt);
        artifact.status = Objects.requireNonNull(status);
        return artifact;
    }

    public void markVerified() { this.status = ArtifactStatus.VERIFIED; }
    public void markQuarantined(String reason) { this.status = ArtifactStatus.QUARANTINED; }
    public void markDeleted(ActorId actor, String reason) { this.status = ArtifactStatus.DELETED; }
    public void markExpired() { this.status = ArtifactStatus.EXPIRED; }

    public boolean isAccessible() {
        return status == ArtifactStatus.STORED || status == ArtifactStatus.VERIFIED;
    }

    // --- Getters ---

    public ArtifactId getId() { return id; }
    public TenantId getTenantId() { return tenantId; }
    public PackageId getPackageId() { return packageId; }
    public DocumentId getDocumentId() { return documentId; }
    public ArtifactType getType() { return type; }
    public ArtifactStorageReference getStorageReference() { return storageReference; }
    public ArtifactStatus getStatus() { return status; }
    public ActorId getCreatedBy() { return createdBy; }
    public Instant getCreatedAt() { return createdAt; }
}

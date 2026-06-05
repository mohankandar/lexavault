package com.lexavault.domain.vault;

import com.lexavault.domain.artifact.ArtifactType;
import com.lexavault.domain.shared.*;

import java.time.Instant;
import java.util.Objects;

/**
 * Represents a registered artifact in the secure vault.
 */
public record VaultEntry(
        TenantId tenantId,
        PackageId packageId,
        DocumentId documentId,
        ArtifactId artifactId,
        ArtifactType artifactType,
        Checksum checksum,
        RetentionPolicy retentionPolicy,
        Instant registeredAt
) {
    public VaultEntry {
        Objects.requireNonNull(tenantId);
        Objects.requireNonNull(packageId);
        Objects.requireNonNull(documentId);
        Objects.requireNonNull(artifactId);
        Objects.requireNonNull(artifactType);
        Objects.requireNonNull(checksum);
        Objects.requireNonNull(retentionPolicy);
        Objects.requireNonNull(registeredAt);
    }
}

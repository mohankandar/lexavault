package com.lexavault.domain.artifact;

import com.lexavault.domain.shared.Checksum;
import com.lexavault.domain.shared.MimeType;

import java.util.Objects;

/**
 * Value object describing where an artifact is stored and its integrity metadata.
 * Named ArtifactStorageReference to avoid confusion with IDP framework StorageReference.
 */
public record ArtifactStorageReference(
        String storagePath,
        Checksum checksum,
        long sizeBytes,
        MimeType mimeType
) {
    public ArtifactStorageReference {
        Objects.requireNonNull(storagePath, "Storage path must not be null");
        if (storagePath.isBlank()) {
            throw new IllegalArgumentException("Storage path must not be blank");
        }
        Objects.requireNonNull(checksum, "Checksum must not be null");
        if (sizeBytes < 0) {
            throw new IllegalArgumentException("Size must be non-negative, got: " + sizeBytes);
        }
        Objects.requireNonNull(mimeType, "MimeType must not be null");
    }
}

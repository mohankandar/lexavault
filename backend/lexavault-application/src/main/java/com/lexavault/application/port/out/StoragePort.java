package com.lexavault.application.port.out;

import com.lexavault.domain.artifact.ArtifactStorageReference;
import com.lexavault.domain.shared.*;

import java.io.InputStream;

/**
 * Outbound port for artifact storage operations.
 * Implemented by infrastructure layer using IDP starter-storage or equivalent.
 */
public interface StoragePort {

    /**
     * Store artifact content and return the storage reference with checksum.
     */
    ArtifactStorageReference store(TenantId tenantId, PackageId packageId, DocumentId documentId,
                                   String artifactType, InputStream content, long sizeBytes,
                                   MimeType mimeType);

    /**
     * Retrieve artifact content by storage reference.
     */
    InputStream retrieve(ArtifactStorageReference reference);

    /**
     * Delete artifact from storage.
     */
    void delete(ArtifactStorageReference reference);

    /**
     * Check if artifact exists in storage.
     */
    boolean exists(ArtifactStorageReference reference);
}

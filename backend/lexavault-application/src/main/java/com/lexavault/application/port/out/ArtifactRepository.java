package com.lexavault.application.port.out;

import com.lexavault.domain.artifact.Artifact;
import com.lexavault.domain.shared.ArtifactId;
import com.lexavault.domain.shared.DocumentId;
import com.lexavault.domain.shared.TenantId;

import java.util.List;
import java.util.Optional;

/**
 * Outbound port for Artifact persistence.
 * Implemented by infrastructure layer.
 */
public interface ArtifactRepository {

    Artifact save(Artifact artifact);

    Optional<Artifact> findById(ArtifactId id, TenantId tenantId);

    List<Artifact> findByDocument(DocumentId documentId, TenantId tenantId);
}

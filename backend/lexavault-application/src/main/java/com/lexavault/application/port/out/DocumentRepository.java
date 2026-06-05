package com.lexavault.application.port.out;

import com.lexavault.domain.document.Document;
import com.lexavault.domain.shared.DocumentId;
import com.lexavault.domain.shared.PackageId;
import com.lexavault.domain.shared.TenantId;

import java.util.List;
import java.util.Optional;

/**
 * Outbound port for Document persistence.
 * Implemented by infrastructure layer.
 */
public interface DocumentRepository {

    Document save(Document document);

    Optional<Document> findById(DocumentId id, TenantId tenantId);

    List<Document> findByPackage(PackageId packageId, TenantId tenantId);
}

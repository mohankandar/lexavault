package com.lexavault.application.port.out;

import com.lexavault.application.shared.PageResult;
import com.lexavault.domain.packageaggregate.DocumentPackage;
import com.lexavault.domain.shared.PackageId;
import com.lexavault.domain.shared.TenantId;

import java.util.Optional;

/**
 * Outbound port for DocumentPackage persistence.
 * Implemented by infrastructure layer.
 */
public interface PackageRepository {

    DocumentPackage save(DocumentPackage pkg);

    Optional<DocumentPackage> findById(PackageId id, TenantId tenantId);

    PageResult<DocumentPackage> findByTenant(TenantId tenantId, String statusFilter,
                                             String packageTypeFilter, int page, int pageSize);
}

package com.lexavault.application.port.out;

import com.lexavault.domain.shared.TenantId;
import com.lexavault.domain.tenant.Tenant;

import java.util.Optional;

/**
 * Outbound port for Tenant persistence.
 * Implemented by infrastructure layer.
 */
public interface TenantRepository {

    Optional<Tenant> findById(TenantId tenantId);

    Optional<Tenant> findByCode(String code);
}

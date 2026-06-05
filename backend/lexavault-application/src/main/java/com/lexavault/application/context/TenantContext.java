package com.lexavault.application.context;

import com.lexavault.domain.shared.ActorId;
import com.lexavault.domain.shared.CorrelationId;
import com.lexavault.domain.shared.TenantId;
import com.lexavault.domain.tenant.TenantCapabilityProfile;

import java.util.Objects;
import java.util.Set;

/**
 * Resolved tenant context for the current request/operation.
 * Created at the API edge, passed through the application layer.
 */
public record TenantContext(
        TenantId tenantId,
        ActorId actor,
        Set<String> roles,
        TenantCapabilityProfile capabilityProfile,
        CorrelationId correlationId
) {
    public TenantContext {
        Objects.requireNonNull(tenantId, "TenantId must not be null");
        Objects.requireNonNull(actor, "Actor must not be null");
        roles = roles == null ? Set.of() : Set.copyOf(roles);
        Objects.requireNonNull(capabilityProfile, "CapabilityProfile must not be null");
        Objects.requireNonNull(correlationId, "CorrelationId must not be null");
    }

    public boolean hasRole(String role) {
        return roles.contains(role);
    }

    public boolean isCapabilityEnabled(String capabilityName) {
        return capabilityProfile.isCapabilityEnabled(capabilityName);
    }
}

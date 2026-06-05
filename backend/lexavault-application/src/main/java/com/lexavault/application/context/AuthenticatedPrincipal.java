package com.lexavault.application.context;

import java.util.Objects;
import java.util.Set;

/**
 * Represents the authenticated user or system client.
 * Framework-neutral; created by the API/security edge.
 */
public record AuthenticatedPrincipal(
        String principalId,
        String displayName,
        PrincipalType type,
        Set<String> roles,
        Set<String> tenantMemberships
) {
    public AuthenticatedPrincipal {
        Objects.requireNonNull(principalId, "principalId must not be null");
        Objects.requireNonNull(type, "type must not be null");
        roles = roles == null ? Set.of() : Set.copyOf(roles);
        tenantMemberships = tenantMemberships == null ? Set.of() : Set.copyOf(tenantMemberships);
    }

    public enum PrincipalType {
        USER,
        SERVICE,
        SYSTEM
    }
}

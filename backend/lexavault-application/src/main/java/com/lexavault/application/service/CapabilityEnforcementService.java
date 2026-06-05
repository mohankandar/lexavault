package com.lexavault.application.service;

import com.lexavault.application.context.TenantContext;
import com.lexavault.application.shared.CapabilityDisabledException;

/**
 * Validates tenant capabilities before allowing operations.
 * Framework-free. Uses domain TenantCapabilityProfile from TenantContext.
 */
public class CapabilityEnforcementService {

    /**
     * Enforce that a capability is enabled. Throws if disabled.
     */
    public void enforce(String capabilityName, TenantContext ctx) {
        if (!ctx.isCapabilityEnabled(capabilityName)) {
            throw new CapabilityDisabledException(capabilityName);
        }
    }

    /**
     * Check if a capability is enabled without throwing.
     */
    public boolean isEnabled(String capabilityName, TenantContext ctx) {
        return ctx.isCapabilityEnabled(capabilityName);
    }
}

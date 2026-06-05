package com.lexavault.application.service;

import com.lexavault.application.context.TenantContext;
import com.lexavault.application.shared.ApplicationException;

/**
 * Validates TenantContext before operations.
 * Framework-free.
 *
 * <p>Note: TenantContext is resolved at the API edge and passed in.
 * This service validates that the resolved context is suitable for use.
 */
public class TenantContextService {

    /**
     * Validate that a TenantContext is usable for tenant-owned operations.
     * Throws if invalid.
     */
    public void validate(TenantContext ctx) {
        if (ctx == null) {
            throw new ApplicationException("TenantContext must not be null");
        }
        if (ctx.tenantId() == null) {
            throw new ApplicationException("TenantId must be resolved before operations");
        }
        if (ctx.actor() == null) {
            throw new ApplicationException("Actor must be identified before operations");
        }
    }
}

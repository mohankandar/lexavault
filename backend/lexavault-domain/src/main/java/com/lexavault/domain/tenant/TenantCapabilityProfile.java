package com.lexavault.domain.tenant;

import com.lexavault.domain.shared.TenantId;

import java.util.*;

/**
 * Defines enabled/disabled capabilities for a tenant.
 */
public class TenantCapabilityProfile {

    private final TenantId tenantId;
    private final Map<String, Capability> capabilities;

    public TenantCapabilityProfile(TenantId tenantId, List<Capability> capabilities) {
        this.tenantId = Objects.requireNonNull(tenantId);
        this.capabilities = new LinkedHashMap<>();
        for (Capability cap : capabilities) {
            this.capabilities.put(cap.name(), cap);
        }
    }

    public boolean isCapabilityEnabled(String capabilityName) {
        var cap = capabilities.get(capabilityName);
        return cap != null && cap.isEnabled();
    }

    public Optional<Capability> getCapability(String capabilityName) {
        return Optional.ofNullable(capabilities.get(capabilityName));
    }

    public List<Capability> getAllCapabilities() {
        return List.copyOf(capabilities.values());
    }

    public List<Capability> getEnabledCapabilities() {
        return capabilities.values().stream().filter(Capability::isEnabled).toList();
    }

    public TenantId getTenantId() {
        return tenantId;
    }
}

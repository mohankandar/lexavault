package com.lexavault.domain.tenant;

import com.lexavault.domain.shared.DomainException;
import com.lexavault.domain.shared.TenantId;

import java.time.Instant;
import java.util.Objects;

/**
 * Tenant aggregate managing tenant identity and lifecycle.
 */
public class Tenant {

    private final TenantId id;
    private final String name;
    private final String code;
    private final Instant createdAt;

    private TenantStatus status;
    private TenantCapabilityProfile capabilityProfile;

    private Tenant(TenantId id, String name, String code, Instant createdAt) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        this.code = Objects.requireNonNull(code);
        this.createdAt = Objects.requireNonNull(createdAt);
        this.status = TenantStatus.DRAFT;
    }

    public static Tenant create(String name, String code) {
        return new Tenant(TenantId.generate(), name, code, Instant.now());
    }

    public static Tenant reconstitute(TenantId id, String name, String code, Instant createdAt,
                                      TenantStatus status, TenantCapabilityProfile profile) {
        var tenant = new Tenant(id, name, code, createdAt);
        tenant.status = status;
        tenant.capabilityProfile = profile;
        return tenant;
    }

    // --- Lifecycle ---

    public void activate() {
        this.status = TenantStatus.ACTIVE;
    }

    public void suspend(String reason) {
        Objects.requireNonNull(reason);
        this.status = TenantStatus.SUSPENDED;
    }

    public void disable(String reason) {
        Objects.requireNonNull(reason);
        this.status = TenantStatus.DISABLED;
    }

    public void archive() {
        this.status = TenantStatus.ARCHIVED;
    }

    // --- Capability ---

    public void setCapabilityProfile(TenantCapabilityProfile profile) {
        this.capabilityProfile = Objects.requireNonNull(profile);
    }

    public boolean isCapabilityEnabled(String capabilityName) {
        if (capabilityProfile == null) return false;
        return capabilityProfile.isCapabilityEnabled(capabilityName);
    }

    // --- Queries ---

    public TenantId getId() { return id; }
    public String getName() { return name; }
    public String getCode() { return code; }
    public Instant getCreatedAt() { return createdAt; }
    public TenantStatus getStatus() { return status; }
    public TenantCapabilityProfile getCapabilityProfile() { return capabilityProfile; }
    public boolean isActive() { return status == TenantStatus.ACTIVE; }
}

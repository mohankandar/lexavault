package com.lexavault.domain.tenant;

import com.lexavault.domain.shared.TenantId;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

class TenantCapabilityTest {

    @Test
    void isCapabilityEnabled_returnsTrue_forEnabledCapability() {
        var profile = new TenantCapabilityProfile(TenantId.generate(), List.of(
                new Capability("MANUAL_UPLOAD", CapabilityStatus.ENABLED),
                new Capability("CLOUD_AI", CapabilityStatus.DISABLED)
        ));

        assertThat(profile.isCapabilityEnabled("MANUAL_UPLOAD")).isTrue();
        assertThat(profile.isCapabilityEnabled("CLOUD_AI")).isFalse();
    }

    @Test
    void isCapabilityEnabled_returnsFalse_forUnknownCapability() {
        var profile = new TenantCapabilityProfile(TenantId.generate(), List.of(
                new Capability("MANUAL_UPLOAD", CapabilityStatus.ENABLED)
        ));

        assertThat(profile.isCapabilityEnabled("DOES_NOT_EXIST")).isFalse();
    }

    @Test
    void previewCapability_isConsideredEnabled() {
        var profile = new TenantCapabilityProfile(TenantId.generate(), List.of(
                new Capability("BATCH_INTAKE", CapabilityStatus.PREVIEW)
        ));

        assertThat(profile.isCapabilityEnabled("BATCH_INTAKE")).isTrue();
    }

    @Test
    void lockedCapability_isConsideredDisabled() {
        var profile = new TenantCapabilityProfile(TenantId.generate(), List.of(
                new Capability("CLOUD_AI", CapabilityStatus.LOCKED_BY_DEPLOYMENT)
        ));

        assertThat(profile.isCapabilityEnabled("CLOUD_AI")).isFalse();
    }

    @Test
    void tenant_usesCapabilityProfile() {
        var tenant = Tenant.create("Test Corp", "test-corp");
        tenant.activate();
        tenant.setCapabilityProfile(new TenantCapabilityProfile(tenant.getId(), List.of(
                new Capability("MANUAL_UPLOAD", CapabilityStatus.ENABLED),
                new Capability("CLOUD_AI", CapabilityStatus.DISABLED)
        )));

        assertThat(tenant.isCapabilityEnabled("MANUAL_UPLOAD")).isTrue();
        assertThat(tenant.isCapabilityEnabled("CLOUD_AI")).isFalse();
        assertThat(tenant.isActive()).isTrue();
    }
}

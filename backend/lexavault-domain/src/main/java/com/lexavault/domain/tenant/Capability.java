package com.lexavault.domain.tenant;

import java.util.Objects;

/**
 * Represents a single tenant capability with its status.
 */
public record Capability(String name, CapabilityStatus status) {

    public Capability {
        Objects.requireNonNull(name, "Capability name must not be null");
        if (name.isBlank()) {
            throw new IllegalArgumentException("Capability name must not be blank");
        }
        Objects.requireNonNull(status, "Capability status must not be null");
    }

    public boolean isEnabled() {
        return status == CapabilityStatus.ENABLED || status == CapabilityStatus.PREVIEW;
    }

    public boolean isDisabled() {
        return !isEnabled();
    }
}

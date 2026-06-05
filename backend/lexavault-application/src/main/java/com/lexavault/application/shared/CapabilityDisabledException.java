package com.lexavault.application.shared;

/**
 * Thrown when a tenant capability is disabled and an operation requires it.
 */
public class CapabilityDisabledException extends ApplicationException {

    private final String capabilityName;

    public CapabilityDisabledException(String capabilityName) {
        super("Capability is disabled: " + capabilityName);
        this.capabilityName = capabilityName;
    }

    public String getCapabilityName() {
        return capabilityName;
    }
}

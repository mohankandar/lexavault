package com.lexavault.application.shared;

/**
 * Thrown when a requested resource does not exist or does not belong to the tenant.
 */
public class ResourceNotFoundException extends ApplicationException {

    private final String resourceType;
    private final String resourceId;

    public ResourceNotFoundException(String resourceType, String resourceId) {
        super("%s not found: %s".formatted(resourceType, resourceId));
        this.resourceType = resourceType;
        this.resourceId = resourceId;
    }

    public String getResourceType() { return resourceType; }
    public String getResourceId() { return resourceId; }
}

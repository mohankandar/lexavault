package com.lexavault.application.intake.command;

import java.util.Map;
import java.util.Objects;

/**
 * Command to create a new document package.
 */
public record CreatePackageCommand(
        String packageTypeCode,
        Map<String, String> metadata
) {
    public CreatePackageCommand {
        Objects.requireNonNull(packageTypeCode, "Package type code must not be null");
        if (packageTypeCode.isBlank()) {
            throw new IllegalArgumentException("Package type code must not be blank");
        }
        metadata = metadata == null ? Map.of() : Map.copyOf(metadata);
    }
}

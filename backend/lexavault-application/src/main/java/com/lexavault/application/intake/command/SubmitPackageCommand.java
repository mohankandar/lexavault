package com.lexavault.application.intake.command;

import com.lexavault.domain.shared.PackageId;

import java.util.Objects;

/**
 * Command to submit a package for processing.
 */
public record SubmitPackageCommand(PackageId packageId) {

    public SubmitPackageCommand {
        Objects.requireNonNull(packageId, "PackageId must not be null");
    }
}

package com.lexavault.application.intake.command;

import com.lexavault.domain.shared.PackageId;

import java.io.InputStream;
import java.util.Objects;

/**
 * Command to upload a document to a package.
 * Uses InputStream for framework-neutral file content access.
 */
public record UploadDocumentCommand(
        PackageId packageId,
        String fileName,
        String mimeType,
        long fileSize,
        InputStream content
) {
    public UploadDocumentCommand {
        Objects.requireNonNull(packageId, "PackageId must not be null");
        Objects.requireNonNull(fileName, "FileName must not be null");
        if (fileName.isBlank()) {
            throw new IllegalArgumentException("FileName must not be blank");
        }
        Objects.requireNonNull(mimeType, "MimeType must not be null");
        if (fileSize <= 0) {
            throw new IllegalArgumentException("File size must be positive");
        }
        Objects.requireNonNull(content, "Content must not be null");
    }
}

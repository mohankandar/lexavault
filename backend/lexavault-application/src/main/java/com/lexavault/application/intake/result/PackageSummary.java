package com.lexavault.application.intake.result;

import com.lexavault.domain.packageaggregate.PackageStatus;
import com.lexavault.domain.shared.PackageId;

import java.time.Instant;

/**
 * Lightweight package summary for list views.
 */
public record PackageSummary(
        PackageId packageId,
        String packageTypeCode,
        PackageStatus status,
        int documentCount,
        Instant createdAt
) {
}

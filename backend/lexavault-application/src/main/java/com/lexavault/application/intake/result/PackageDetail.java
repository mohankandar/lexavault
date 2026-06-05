package com.lexavault.application.intake.result;

import com.lexavault.domain.packageaggregate.PackageStatus;
import com.lexavault.domain.shared.DocumentId;
import com.lexavault.domain.shared.PackageId;

import java.time.Instant;
import java.util.List;
import java.util.Map;

/**
 * Full package detail for detail view.
 */
public record PackageDetail(
        PackageId packageId,
        String packageTypeCode,
        PackageStatus status,
        Map<String, String> metadata,
        List<DocumentId> documentIds,
        Instant createdAt,
        String createdBy
) {
}

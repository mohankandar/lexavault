package com.lexavault.application.intake.result;

import com.lexavault.domain.packageaggregate.PackageStatus;
import com.lexavault.domain.shared.PackageId;

public record CreatePackageResult(PackageId packageId, PackageStatus status) {
}

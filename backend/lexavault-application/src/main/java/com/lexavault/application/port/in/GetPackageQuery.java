package com.lexavault.application.port.in;

import com.lexavault.application.context.TenantContext;
import com.lexavault.application.intake.result.PackageDetail;
import com.lexavault.domain.shared.PackageId;

import java.util.Optional;

public interface GetPackageQuery {

    Optional<PackageDetail> execute(PackageId packageId, TenantContext ctx);
}

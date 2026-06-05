package com.lexavault.application.port.in;

import com.lexavault.application.context.TenantContext;
import com.lexavault.application.intake.result.PackageSummary;
import com.lexavault.application.shared.PageResult;

public interface ListPackagesQuery {

    PageResult<PackageSummary> execute(PackageQueryCriteria criteria, TenantContext ctx);

    /**
     * Query criteria for listing packages.
     */
    record PackageQueryCriteria(
            String statusFilter,
            String packageTypeFilter,
            int page,
            int pageSize
    ) {
        public PackageQueryCriteria {
            if (page < 0) throw new IllegalArgumentException("page must be >= 0");
            if (pageSize < 1 || pageSize > 100) throw new IllegalArgumentException("pageSize must be 1-100");
        }

        public static PackageQueryCriteria defaultCriteria() {
            return new PackageQueryCriteria(null, null, 0, 20);
        }
    }
}

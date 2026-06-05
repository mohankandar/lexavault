package com.lexavault.application.port.in;

import com.lexavault.application.context.TenantContext;
import com.lexavault.application.intake.command.CreatePackageCommand;
import com.lexavault.application.intake.result.CreatePackageResult;

public interface CreatePackageUseCase {

    CreatePackageResult execute(CreatePackageCommand command, TenantContext ctx);
}

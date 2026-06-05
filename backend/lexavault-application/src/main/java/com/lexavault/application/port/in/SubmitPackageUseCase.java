package com.lexavault.application.port.in;

import com.lexavault.application.context.TenantContext;
import com.lexavault.application.intake.command.SubmitPackageCommand;

public interface SubmitPackageUseCase {

    void execute(SubmitPackageCommand command, TenantContext ctx);
}

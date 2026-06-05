package com.lexavault.application.port.in;

import com.lexavault.application.context.TenantContext;
import com.lexavault.application.intake.command.UploadDocumentCommand;
import com.lexavault.application.intake.result.UploadDocumentResult;

public interface UploadDocumentUseCase {

    UploadDocumentResult execute(UploadDocumentCommand command, TenantContext ctx);
}

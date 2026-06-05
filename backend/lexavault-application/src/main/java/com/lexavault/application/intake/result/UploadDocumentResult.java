package com.lexavault.application.intake.result;

import com.lexavault.domain.document.DocumentStatus;
import com.lexavault.domain.shared.ArtifactId;
import com.lexavault.domain.shared.DocumentId;

public record UploadDocumentResult(DocumentId documentId, ArtifactId artifactId, DocumentStatus status) {
}

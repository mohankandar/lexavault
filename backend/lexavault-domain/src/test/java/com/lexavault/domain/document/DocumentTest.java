package com.lexavault.domain.document;

import com.lexavault.domain.shared.*;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class DocumentTest {

    private static final TenantId TENANT = TenantId.generate();
    private static final PackageId PACKAGE = PackageId.generate();
    private static final ActorId ACTOR = ActorId.of("user-1");

    private Document createDocument() {
        return Document.create(TENANT, PACKAGE, FileName.of("loan.pdf"), MimeType.APPLICATION_PDF, ACTOR);
    }

    @Test
    void create_hasRegisteredStatus() {
        var doc = createDocument();

        assertThat(doc.getStatus()).isEqualTo(DocumentStatus.REGISTERED);
        assertThat(doc.getFileName().value()).isEqualTo("loan.pdf");
        assertThat(doc.getMimeType().isPdf()).isTrue();
    }

    @Test
    void happyPath_fullLifecycle() {
        var doc = createDocument();
        var originalId = ArtifactId.generate();
        var redactedId = ArtifactId.generate();

        doc.markOriginalStored(originalId);
        assertThat(doc.getStatus()).isEqualTo(DocumentStatus.ORIGINAL_STORED);

        doc.markTextExtractionPending();
        assertThat(doc.getStatus()).isEqualTo(DocumentStatus.TEXT_EXTRACTION_PENDING);

        doc.markTextExtractionCompleted();
        assertThat(doc.getStatus()).isEqualTo(DocumentStatus.TEXT_EXTRACTION_COMPLETED);

        doc.markDetectionPending();
        doc.markDetectionCompleted();
        doc.markPolicyEvaluated();
        doc.markRedactionPending();
        doc.markRedactionCompleted(redactedId);
        assertThat(doc.getStatus()).isEqualTo(DocumentStatus.REDACTION_COMPLETED);

        doc.markVaultRegistered();
        doc.markReadyForAccess();
        assertThat(doc.getStatus()).isEqualTo(DocumentStatus.READY_FOR_ACCESS);
        assertThat(doc.isTerminal()).isTrue();
    }

    @Test
    void invalidTransition_rejected() {
        var doc = createDocument();

        assertThatThrownBy(() -> doc.markTextExtractionPending())
                .isInstanceOf(InvalidStateTransitionException.class);
    }

    @Test
    void markReviewRequired_fromNonTerminalState() {
        var doc = createDocument();
        doc.markOriginalStored(ArtifactId.generate());
        doc.markTextExtractionPending();
        doc.markTextExtractionCompleted();
        doc.markDetectionPending();
        doc.markDetectionCompleted();
        doc.markPolicyEvaluated();
        doc.markRedactionPending();

        doc.markReviewRequired("Low confidence finding");

        assertThat(doc.getStatus()).isEqualTo(DocumentStatus.REVIEW_REQUIRED);
    }

    @Test
    void markFailed_rejectsTerminalState() {
        var doc = createDocument();
        doc.markOriginalStored(ArtifactId.generate());
        doc.markTextExtractionPending();
        doc.markTextExtractionCompleted();
        doc.markDetectionPending();
        doc.markDetectionCompleted();
        doc.markPolicyEvaluated();
        doc.markRedactionPending();
        doc.markRedactionCompleted(ArtifactId.generate());
        doc.markVaultRegistered();
        doc.markReadyForAccess();

        assertThatThrownBy(() -> doc.markFailed("late failure"))
                .isInstanceOf(InvalidStateTransitionException.class);
    }

    @Test
    void classify_setsDocumentType() {
        var doc = createDocument();

        doc.classify(DocumentType.of("LOAN_APPLICATION"), Confidence.of(0.95));

        assertThat(doc.getDocumentType()).isPresent().hasValue(DocumentType.of("LOAN_APPLICATION"));
        assertThat(doc.getClassificationConfidence()).isPresent();
    }
}

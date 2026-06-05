package com.lexavault.domain.packageaggregate;

import com.lexavault.domain.shared.*;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class DocumentPackageTest {

    private static final TenantId TENANT = TenantId.generate();
    private static final ActorId ACTOR = ActorId.of("user-1");

    @Test
    void createPackage_hasReceivedStatus() {
        var pkg = DocumentPackage.create(TENANT, PackageType.of("MORTGAGE"), PackageMetadata.empty(), ACTOR);

        assertThat(pkg.getStatus()).isEqualTo(PackageStatus.RECEIVED);
        assertThat(pkg.getTenantId()).isEqualTo(TENANT);
        assertThat(pkg.getPackageType().code()).isEqualTo("MORTGAGE");
        assertThat(pkg.isTerminal()).isFalse();
    }

    @Test
    void submit_transitionsToProcessing() {
        var pkg = DocumentPackage.create(TENANT, PackageType.of("MORTGAGE"), PackageMetadata.empty(), ACTOR);

        pkg.submit(ACTOR);

        assertThat(pkg.getStatus()).isEqualTo(PackageStatus.PROCESSING);
    }

    @Test
    void markCompleted_fromProcessing() {
        var pkg = DocumentPackage.create(TENANT, PackageType.of("MORTGAGE"), PackageMetadata.empty(), ACTOR);
        pkg.submit(ACTOR);

        pkg.markCompleted();

        assertThat(pkg.getStatus()).isEqualTo(PackageStatus.COMPLETED);
        assertThat(pkg.isTerminal()).isTrue();
    }

    @Test
    void markFailed_fromProcessing() {
        var pkg = DocumentPackage.create(TENANT, PackageType.of("MORTGAGE"), PackageMetadata.empty(), ACTOR);
        pkg.submit(ACTOR);

        pkg.markFailed("OCR provider unavailable");

        assertThat(pkg.getStatus()).isEqualTo(PackageStatus.FAILED);
        assertThat(pkg.isTerminal()).isTrue();
    }

    @Test
    void cannotTransition_fromTerminalState() {
        var pkg = DocumentPackage.create(TENANT, PackageType.of("MORTGAGE"), PackageMetadata.empty(), ACTOR);
        pkg.submit(ACTOR);
        pkg.markCompleted();

        assertThatThrownBy(() -> pkg.markProcessing())
                .isInstanceOf(InvalidStateTransitionException.class)
                .hasMessageContaining("COMPLETED");
    }

    @Test
    void cancel_rejectsTerminalState() {
        var pkg = DocumentPackage.create(TENANT, PackageType.of("MORTGAGE"), PackageMetadata.empty(), ACTOR);
        pkg.submit(ACTOR);
        pkg.markFailed("error");

        assertThatThrownBy(() -> pkg.cancel(ACTOR, "changed mind"))
                .isInstanceOf(DomainException.class);
    }

    @Test
    void addDocument_tracksDocumentIds() {
        var pkg = DocumentPackage.create(TENANT, PackageType.of("MORTGAGE"), PackageMetadata.empty(), ACTOR);
        var docId = DocumentId.generate();

        pkg.addDocument(docId);

        assertThat(pkg.getDocumentIds()).containsExactly(docId);
        assertThat(pkg.documentCount()).isEqualTo(1);
    }

    @Test
    void addDocument_deduplicates() {
        var pkg = DocumentPackage.create(TENANT, PackageType.of("MORTGAGE"), PackageMetadata.empty(), ACTOR);
        var docId = DocumentId.generate();

        pkg.addDocument(docId);
        pkg.addDocument(docId);

        assertThat(pkg.documentCount()).isEqualTo(1);
    }
}

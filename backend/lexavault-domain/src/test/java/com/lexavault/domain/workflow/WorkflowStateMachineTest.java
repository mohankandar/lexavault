package com.lexavault.domain.workflow;

import com.lexavault.domain.document.DocumentStatus;
import com.lexavault.domain.packageaggregate.PackageStatus;
import com.lexavault.domain.review.ReviewStatus;
import com.lexavault.domain.shared.InvalidStateTransitionException;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class WorkflowStateMachineTest {

    // --- Package transitions ---

    @Test
    void package_receivedToProcessing_isValid() {
        assertThat(WorkflowStateMachine.isValidTransition(PackageStatus.RECEIVED, PackageStatus.PROCESSING)).isTrue();
    }

    @Test
    void package_completedToProcessing_isInvalid() {
        assertThat(WorkflowStateMachine.isValidTransition(PackageStatus.COMPLETED, PackageStatus.PROCESSING)).isFalse();
    }

    @Test
    void package_validateTransition_throwsOnInvalid() {
        assertThatThrownBy(() -> WorkflowStateMachine.validateTransition(PackageStatus.FAILED, PackageStatus.PROCESSING))
                .isInstanceOf(InvalidStateTransitionException.class)
                .hasMessageContaining("FAILED")
                .hasMessageContaining("PROCESSING");
    }

    // --- Document transitions ---

    @Test
    void document_registeredToOriginalStored_isValid() {
        assertThat(WorkflowStateMachine.isValidTransition(DocumentStatus.REGISTERED, DocumentStatus.ORIGINAL_STORED)).isTrue();
    }

    @Test
    void document_registeredToDetectionPending_isInvalid() {
        assertThat(WorkflowStateMachine.isValidTransition(DocumentStatus.REGISTERED, DocumentStatus.DETECTION_PENDING)).isFalse();
    }

    @Test
    void document_readyForAccess_isTerminal() {
        assertThat(WorkflowStateMachine.isValidTransition(DocumentStatus.READY_FOR_ACCESS, DocumentStatus.FAILED)).isFalse();
    }

    @Test
    void document_anyNonTerminalToReviewRequired_isValid() {
        // Review can be triggered from REDACTION_PENDING (e.g., redaction failure)
        assertThat(WorkflowStateMachine.isValidTransition(DocumentStatus.REDACTION_PENDING, DocumentStatus.REVIEW_REQUIRED)).isTrue();
    }

    // --- Review transitions ---

    @Test
    void review_queuedToAssigned_isValid() {
        assertThat(WorkflowStateMachine.isValidTransition(ReviewStatus.QUEUED, ReviewStatus.ASSIGNED)).isTrue();
    }

    @Test
    void review_completedToAssigned_isInvalid() {
        assertThat(WorkflowStateMachine.isValidTransition(ReviewStatus.COMPLETED, ReviewStatus.ASSIGNED)).isFalse();
    }

    @Test
    void review_approvedToCompleted_isValid() {
        assertThat(WorkflowStateMachine.isValidTransition(ReviewStatus.APPROVED, ReviewStatus.COMPLETED)).isTrue();
    }
}

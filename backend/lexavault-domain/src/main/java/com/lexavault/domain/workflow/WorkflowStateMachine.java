package com.lexavault.domain.workflow;

import com.lexavault.domain.document.DocumentStatus;
import com.lexavault.domain.packageaggregate.PackageStatus;
import com.lexavault.domain.review.ReviewStatus;
import com.lexavault.domain.shared.InvalidStateTransitionException;

import java.util.*;

/**
 * Domain service that validates legal state transitions.
 * Pure function: no side effects, no external calls.
 */
public final class WorkflowStateMachine {

    private static final Map<PackageStatus, Set<PackageStatus>> PACKAGE_TRANSITIONS;
    private static final Map<DocumentStatus, Set<DocumentStatus>> DOCUMENT_TRANSITIONS;
    private static final Map<ReviewStatus, Set<ReviewStatus>> REVIEW_TRANSITIONS;

    static {
        PACKAGE_TRANSITIONS = Map.of(
                PackageStatus.RECEIVED, EnumSet.of(PackageStatus.REGISTERING, PackageStatus.PROCESSING, PackageStatus.FAILED, PackageStatus.CANCELLED),
                PackageStatus.REGISTERING, EnumSet.of(PackageStatus.PROCESSING, PackageStatus.FAILED, PackageStatus.CANCELLED),
                PackageStatus.PROCESSING, EnumSet.of(PackageStatus.REVIEW_REQUIRED, PackageStatus.COMPLETED, PackageStatus.FAILED, PackageStatus.CANCELLED),
                PackageStatus.REVIEW_REQUIRED, EnumSet.of(PackageStatus.PROCESSING, PackageStatus.COMPLETED, PackageStatus.FAILED, PackageStatus.CANCELLED),
                PackageStatus.COMPLETED, EnumSet.noneOf(PackageStatus.class),
                PackageStatus.FAILED, EnumSet.noneOf(PackageStatus.class),
                PackageStatus.CANCELLED, EnumSet.noneOf(PackageStatus.class)
        );

        DOCUMENT_TRANSITIONS = new EnumMap<>(DocumentStatus.class);
        DOCUMENT_TRANSITIONS.put(DocumentStatus.REGISTERED, EnumSet.of(DocumentStatus.ORIGINAL_STORED, DocumentStatus.FAILED, DocumentStatus.CANCELLED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.ORIGINAL_STORED, EnumSet.of(DocumentStatus.TEXT_EXTRACTION_PENDING, DocumentStatus.FAILED, DocumentStatus.CANCELLED, DocumentStatus.REVIEW_REQUIRED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.TEXT_EXTRACTION_PENDING, EnumSet.of(DocumentStatus.TEXT_EXTRACTION_COMPLETED, DocumentStatus.FAILED, DocumentStatus.REVIEW_REQUIRED, DocumentStatus.CANCELLED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.TEXT_EXTRACTION_COMPLETED, EnumSet.of(DocumentStatus.DETECTION_PENDING, DocumentStatus.FAILED, DocumentStatus.REVIEW_REQUIRED, DocumentStatus.CANCELLED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.DETECTION_PENDING, EnumSet.of(DocumentStatus.DETECTION_COMPLETED, DocumentStatus.FAILED, DocumentStatus.REVIEW_REQUIRED, DocumentStatus.CANCELLED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.DETECTION_COMPLETED, EnumSet.of(DocumentStatus.POLICY_EVALUATED, DocumentStatus.FAILED, DocumentStatus.REVIEW_REQUIRED, DocumentStatus.CANCELLED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.POLICY_EVALUATED, EnumSet.of(DocumentStatus.REDACTION_PENDING, DocumentStatus.REVIEW_REQUIRED, DocumentStatus.FAILED, DocumentStatus.CANCELLED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.REDACTION_PENDING, EnumSet.of(DocumentStatus.REDACTION_COMPLETED, DocumentStatus.FAILED, DocumentStatus.REVIEW_REQUIRED, DocumentStatus.CANCELLED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.REDACTION_COMPLETED, EnumSet.of(DocumentStatus.REVIEW_REQUIRED, DocumentStatus.VAULT_REGISTERED, DocumentStatus.FAILED, DocumentStatus.CANCELLED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.REVIEW_REQUIRED, EnumSet.of(DocumentStatus.REVIEW_COMPLETED, DocumentStatus.FAILED, DocumentStatus.CANCELLED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.REVIEW_COMPLETED, EnumSet.of(DocumentStatus.VAULT_REGISTERED, DocumentStatus.FAILED, DocumentStatus.CANCELLED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.VAULT_REGISTERED, EnumSet.of(DocumentStatus.READY_FOR_ACCESS, DocumentStatus.FAILED));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.READY_FOR_ACCESS, EnumSet.noneOf(DocumentStatus.class));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.FAILED, EnumSet.noneOf(DocumentStatus.class));
        DOCUMENT_TRANSITIONS.put(DocumentStatus.CANCELLED, EnumSet.noneOf(DocumentStatus.class));

        REVIEW_TRANSITIONS = Map.of(
                ReviewStatus.QUEUED, EnumSet.of(ReviewStatus.ASSIGNED, ReviewStatus.CANCELLED),
                ReviewStatus.ASSIGNED, EnumSet.of(ReviewStatus.IN_REVIEW, ReviewStatus.CANCELLED),
                ReviewStatus.IN_REVIEW, EnumSet.of(ReviewStatus.CORRECTED, ReviewStatus.APPROVED, ReviewStatus.REPROCESS_REQUESTED, ReviewStatus.CANCELLED),
                ReviewStatus.CORRECTED, EnumSet.of(ReviewStatus.APPROVED, ReviewStatus.REPROCESS_REQUESTED, ReviewStatus.CANCELLED),
                ReviewStatus.APPROVED, EnumSet.of(ReviewStatus.COMPLETED),
                ReviewStatus.REPROCESS_REQUESTED, EnumSet.of(ReviewStatus.COMPLETED),
                ReviewStatus.REJECTED, EnumSet.of(ReviewStatus.COMPLETED),
                ReviewStatus.COMPLETED, EnumSet.noneOf(ReviewStatus.class),
                ReviewStatus.CANCELLED, EnumSet.noneOf(ReviewStatus.class)
        );
    }

    private WorkflowStateMachine() {}

    public static boolean isValidTransition(PackageStatus from, PackageStatus to) {
        return PACKAGE_TRANSITIONS.getOrDefault(from, EnumSet.noneOf(PackageStatus.class)).contains(to);
    }

    public static boolean isValidTransition(DocumentStatus from, DocumentStatus to) {
        return DOCUMENT_TRANSITIONS.getOrDefault(from, EnumSet.noneOf(DocumentStatus.class)).contains(to);
    }

    public static boolean isValidTransition(ReviewStatus from, ReviewStatus to) {
        return REVIEW_TRANSITIONS.getOrDefault(from, EnumSet.noneOf(ReviewStatus.class)).contains(to);
    }

    public static void validateTransition(PackageStatus from, PackageStatus to) {
        if (!isValidTransition(from, to)) {
            throw new InvalidStateTransitionException("DocumentPackage", from.name(), to.name());
        }
    }

    public static void validateTransition(DocumentStatus from, DocumentStatus to) {
        if (!isValidTransition(from, to)) {
            throw new InvalidStateTransitionException("Document", from.name(), to.name());
        }
    }

    public static void validateTransition(ReviewStatus from, ReviewStatus to) {
        if (!isValidTransition(from, to)) {
            throw new InvalidStateTransitionException("ReviewTask", from.name(), to.name());
        }
    }
}

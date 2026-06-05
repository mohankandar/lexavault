package com.lexavault.application.port.out;

import com.lexavault.domain.shared.DocumentId;
import com.lexavault.domain.shared.TenantId;

/**
 * Outbound port for document processing concurrency control.
 * Ensures a single document is not processed by two workers at the same time.
 *
 * <p>Implementation in infrastructure layer will use database-level locking
 * (optimistic locking, status-based CAS, or SELECT FOR UPDATE).
 *
 * <p>Worker and application layers own concurrency control.
 * Domain layer does not manage threads.
 */
public interface ProcessingLockPort {

    /**
     * Attempt to claim a document for processing.
     * Returns true if this caller successfully claimed the lock.
     * Returns false if another worker already owns processing.
     */
    boolean tryClaimForProcessing(DocumentId documentId, TenantId tenantId, String workerInstanceId);

    /**
     * Release the processing claim for a document.
     */
    void releaseProcessingClaim(DocumentId documentId, TenantId tenantId);
}

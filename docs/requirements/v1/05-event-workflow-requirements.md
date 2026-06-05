# LexaVault V1 Event and Workflow Requirements

## 1. Purpose

LexaVault shall define workflow states and domain events from the beginning.

Initial implementation may use in-process domain events, but the architecture shall not block future outbox pattern or broker integration.

## 2. Workflow Principles

1. Package and document workflows shall be explicit.
2. State transitions shall be controlled and validated.
3. Important state changes shall produce domain events.
4. Compliance-relevant actions shall produce audit events.
5. Workflow shall be idempotent where possible.
6. Failed operations shall be retryable where safe.
7. The workflow timeline shall be visible in UI.
8. Event design shall support future asynchronous workers.

## 3. Package States

Package states:

- RECEIVED
- REGISTERING
- PROCESSING
- REVIEW_REQUIRED
- COMPLETED
- FAILED
- CANCELLED

## 4. Document States

Document states:

- REGISTERED
- ORIGINAL_STORED
- TEXT_EXTRACTION_PENDING
- TEXT_EXTRACTION_COMPLETED
- DETECTION_PENDING
- DETECTION_COMPLETED
- POLICY_EVALUATED
- REDACTION_PENDING
- REDACTION_COMPLETED
- REVIEW_REQUIRED
- REVIEW_COMPLETED
- VAULT_REGISTERED
- READY_FOR_ACCESS
- FAILED
- CANCELLED

## 5. Review States

Review states:

- REVIEW_REQUIRED
- QUEUED
- ASSIGNED
- IN_REVIEW
- CORRECTED
- REPROCESS_REQUESTED
- APPROVED
- REJECTED
- COMPLETED
- CANCELLED

## 6. Access Request States

Access request states:

- REQUESTED
- APPROVED
- DENIED
- EXPIRED
- CANCELLED

## 7. Workflow Timeline

LexaVault shall maintain workflow timeline records.

Each timeline record shall include:

- Timeline ID
- Tenant ID
- Package ID
- Document ID where applicable
- Previous state
- New state
- Actor/process
- Reason
- Correlation ID
- Timestamp
- Metadata

## 8. Domain Events

LexaVault shall define domain events such as:

- PackageReceived
- PackageRegistered
- PackageSubmitted
- DocumentUploaded
- OriginalArtifactStored
- TextExtractionRequested
- TextExtractionCompleted
- TextExtractionFailed
- OcrRequested
- OcrCompleted
- OcrFailed
- DetectionRequested
- DetectionCompleted
- PolicyEvaluated
- RedactionRequested
- RedactionCompleted
- RedactionFailed
- ReviewRequired
- ReviewTaskAssigned
- ReviewCompleted
- VaultRegistered
- ReadyForAccess
- ArtifactAccessed
- OriginalAccessRequested
- OriginalAccessApproved
- OriginalAccessDenied
- TenantCapabilityChanged
- PolicyChanged
- AiProviderChanged

## 9. Event Metadata

Every domain event shall include:

- Event ID
- Event type
- Tenant ID
- Package ID where applicable
- Document ID where applicable
- Correlation ID
- Causation ID where applicable
- Actor/process
- Timestamp
- Payload version
- Payload

## 10. Audit Events vs Domain Events

Domain events drive product workflow.

Audit events record compliance history.

They must not be treated as the same thing.

Examples:

- Domain event: RedactionCompleted
- Audit event: User downloaded redacted artifact

Some actions may produce both a domain event and an audit event.

## 11. Initial Event Implementation

P0 implementation may use:

- In-process domain event publisher
- Transactional application events
- Workflow timeline records
- Synchronous handlers where safe

P1/V2 may add:

- Outbox table
- Async worker dispatch
- Broker integration
- Dead-letter queue
- Replay support
- External event publishing

## 12. Idempotency Requirements

LexaVault shall support idempotency for:

- API intake
- Document upload
- Batch intake
- Processing requests
- Reprocessing requests
- Redaction jobs
- External callback handling later

Idempotency record shall include:

- Tenant ID
- Idempotency key
- Operation type
- Request hash
- Result reference
- Expiration
- Created timestamp

## 13. Retry and Failure Requirements

1. Processing failures shall be recorded.
2. Retryable failures shall be distinguishable from non-retryable failures.
3. Retry attempts shall be counted.
4. Retry shall not duplicate artifacts or findings.
5. Reprocessing shall create a new processing version or clear previous non-final outputs according to policy.
6. Failed packages/documents shall show safe failure reasons in UI.

## 14. Future Outbox Readiness

Architecture shall support future outbox pattern.

Outbox event shall include:

- Outbox ID
- Event ID
- Event type
- Tenant ID
- Payload
- Status
- Attempt count
- Next retry timestamp
- Created timestamp
- Last error

Outbox implementation is not required in first vertical slice unless explicitly approved.

## 15. Acceptance Criteria

1. Package/document state transitions are controlled.
2. Workflow timeline is recorded.
3. Significant actions publish domain events.
4. Compliance actions publish audit events.
5. First vertical slice can run with in-process events.
6. Architecture does not block future outbox/broker.
7. Reprocessing and retry do not corrupt records.

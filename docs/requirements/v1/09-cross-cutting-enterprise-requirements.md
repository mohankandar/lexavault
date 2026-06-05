# LexaVault V1 Cross-Cutting Enterprise Requirements

## 1. Purpose

This document captures enterprise-grade requirements that cut across LexaVault modules.

These requirements are important for demo readiness, on-prem readiness, SaaS readiness, and client trust. They should not all be implemented in the first vertical slice, but the architecture must place them correctly from the beginning.

The requirements in this document apply across:

- Intake
- Document understanding
- AI processing
- Redaction
- Review
- Vault/access
- Audit
- Tenant administration
- Deployment
- UI
- API

## 2. Malware and Content Safety Requirements

### 2.1 Malware Scanning

LexaVault shall support malware scanning for documents received through any intake channel.

Applicable intake channels include:

- Manual UI upload
- API intake
- Secure folder/batch intake
- Scanner intake
- SFTP/object-storage drop intake
- Future email/webhook intake

### 2.2 Malware Scan Behavior

1. WHEN malware scanning is enabled for a tenant or deployment, THEN documents shall be scanned before text extraction, OCR, AI processing, redaction, or vault registration.
2. WHEN malware is detected, THEN LexaVault shall quarantine or reject the document according to tenant policy.
3. WHEN malware scanning is disabled, THEN the decision shall be explicit in deployment or tenant configuration.
4. Malware scan results shall be recorded in document processing metadata.
5. Malware scan failures shall route to review, quarantine, or failed state based on tenant policy.
6. Malware-related actions shall be audited.

### 2.3 P0/P1 Guidance

- P0 architecture: malware scan step and provider interface must be represented in the workflow.
- P1 implementation: full scanner provider integration may be implemented based on deployment need.
- Local/demo mode may use a no-op scanner only if clearly labeled as demo-only.

## 3. Redaction Quality Verification Requirements

### 3.1 Redaction Verification

LexaVault shall verify redacted artifacts after redaction.

The verification goal is to ensure sensitive values are not still visible or text-extractable from supported redacted outputs.

### 3.2 Verification Checks

For supported PDF outputs, verification shall check where practical:

- Redacted text is not visible in rendered output.
- Redacted values are not extractable from the PDF text layer.
- Redacted values are not present in obvious metadata fields.
- Redaction boxes/areas align with expected coordinates where coordinates are available.
- Output artifact can be opened/read as a valid PDF.
- Output checksum/hash is captured.

### 3.3 Verification Failure Behavior

1. WHEN verification succeeds, THEN artifact may proceed to review/vault/ready state.
2. WHEN verification fails, THEN artifact shall not be released.
3. WHEN verification fails, THEN document shall route to REVIEW_REQUIRED or FAILED based on tenant policy.
4. Verification failure shall be audited.
5. UI shall show a safe failure reason.

### 3.4 Priority

- P0: verification must exist for first supported redacted PDF slice.
- P1: deeper PDF metadata/object-level verification and redaction certificate/report.

## 4. Retention, Purge, Quarantine, and Legal Hold Requirements

### 4.1 Retention Policy

LexaVault shall support tenant-configurable retention policy for packages, documents, artifacts, AI metadata, feedback records, and audit records.

Retention policy shall control:

- Original artifact retention
- Redacted artifact retention
- Extracted text/layout retention
- Review preview retention
- AI decision metadata retention
- Raw AI input/output retention if enabled
- Feedback record retention
- Audit retention

### 4.2 Purge and Deletion

1. LexaVault shall support authorized deletion/purge according to tenant policy.
2. Purge shall be audited.
3. Purge shall not occur when legal hold is active.
4. Purge shall safely handle storage artifact deletion and metadata status update.
5. Purge shall not silently remove audit records unless audit retention policy allows it.

### 4.3 Quarantine

LexaVault shall support quarantine status for documents/artifacts that should not proceed through normal workflow.

Quarantine reasons may include:

- Malware detected
- Unsupported document
- Provider failure
- Suspected corruption
- Security policy violation
- Manual admin action

### 4.4 Legal Hold

Legal hold is P1 but architecture shall support it.

Legal hold shall prevent deletion/purge of affected records and artifacts until released by authorized user.

## 5. Key Management and Encryption Requirements

### 5.1 Encryption Expectations

LexaVault shall support secure storage and encryption configuration suitable for local/demo, on-prem, and SaaS-ready deployments.

LexaVault shall not hardcode encryption keys or secrets.

### 5.2 Key Management Modes

LexaVault architecture shall support or be designed to support:

- Platform-managed keys
- Customer-managed keys
- Deployment-managed keys
- KMS integration later
- Per-tenant key reference later

### 5.3 Storage Encryption

1. Storage provider configuration shall support encryption-at-rest expectations.
2. On-prem customers may use their own storage encryption.
3. SaaS mode may use cloud KMS/object-storage encryption later.
4. Encryption configuration shall be documented.
5. LexaVault shall record key reference metadata where applicable without storing raw keys.

### 5.4 Transport Security

Production deployments shall use TLS for external communication.

Provider calls to AI/OCR/storage/customer endpoints shall support secure transport where the provider supports it.

## 6. Notification Requirements

### 6.1 Notification Channels

LexaVault shall support notification capability.

Notification channels may include:

- In-app notifications
- Email notifications later
- Webhook notifications later
- External system callbacks later

### 6.2 Notification Events

LexaVault shall support notifications for:

- Package processing completed
- Package/document failed
- Review task created
- Review task assigned
- Redaction completed
- Redaction verification failed
- Original access requested
- Original access approved/denied
- Provider failure
- Batch intake failure
- Policy/capability changed where appropriate

### 6.3 Priority

- P0: in-app indication/queue visibility for review and failed work.
- P1: email notifications and notification preferences.
- V2: webhook/subscription notification model.

## 7. Access Request Workflow Requirements

### 7.1 Purpose

Original artifact access and other elevated operations may require an access request workflow.

### 7.2 Access Request Use Cases

Access requests may apply to:

- Original artifact view/download
- Restricted redacted artifact access
- Audit export
- Dataset export
- Admin override
- Legal hold release
- Reprocess with privileged policy

### 7.3 Access Request Fields

Access request shall include:

- Request ID
- Tenant ID
- Requested resource type
- Requested resource ID
- Requesting user
- Reason/justification
- Requested action
- Status
- Approver
- Decision timestamp
- Expiration timestamp
- Audit reference

### 7.4 Access Request States

Access request states shall include:

- REQUESTED
- APPROVED
- DENIED
- EXPIRED
- CANCELLED

### 7.5 Acceptance Criteria

1. WHEN original artifact access requires approval, THEN LexaVault shall create an access request.
2. WHEN access is approved, THEN access shall be limited by role, tenant, resource, and expiration.
3. WHEN access is denied, THEN original artifact shall remain inaccessible.
4. Every request, approval, denial, and access action shall be audited.

## 8. Tenant Onboarding and Administration Requirements

### 8.1 Tenant Lifecycle

LexaVault shall support tenant lifecycle operations.

Tenant lifecycle states shall include:

- DRAFT
- ACTIVE
- SUSPENDED
- DISABLED
- ARCHIVED

### 8.2 Tenant Onboarding

Tenant onboarding shall support:

- Create tenant
- Configure deployment mode
- Seed tenant capability profile
- Seed default package/document types
- Seed default redaction policy
- Configure storage provider
- Configure AI/OCR provider
- Configure authentication/identity settings
- Configure retention policy
- Configure roles/groups
- Activate tenant

### 8.3 Tenant Administration

Tenant admin shall be able to manage:

- Capabilities
- Policies
- AI/OCR provider settings
- Retention settings
- Intake channel settings
- Access settings
- Users/role mappings where applicable
- Audit visibility settings

### 8.4 Priority

- P0: seeded default tenant for first slice.
- P1: tenant onboarding/admin UI.
- SaaS-ready architecture: tenant lifecycle model from day one.

## 9. Integration Output and Export Requirements

### 9.1 Output Channels

LexaVault shall support or be designed to support configurable output channels.

Output channels may include:

- Redacted artifact download
- Redacted artifact view
- Package result API
- Metadata export
- Audit export
- Redaction report export
- Secure output folder later
- External webhook callback later
- External system delivery later

### 9.2 Output Configuration

Output behavior shall be configurable by tenant and capability.

Configuration may include:

- Enabled output channels
- Allowed artifact types
- Allowed roles
- Destination configuration
- Export format
- Callback URL or output folder
- Retry policy
- Failure handling

### 9.3 Output Audit

Every output/export action shall be audited.

## 10. AI Resource, Runtime, and Safety Requirements

### 10.1 AI Resource Controls

Because AI is part of V1, LexaVault shall support resource controls for AI provider calls.

Controls shall include:

- Timeout
- Retry count
- Maximum pages per call
- Maximum characters/tokens per call
- Provider concurrency limit
- Per-tenant provider enable/disable
- Provider health check
- Fallback behavior
- Failure routing

### 10.2 Local Model Capacity

For local/on-prem AI providers, LexaVault shall support configuration for local model capacity and failure behavior.

Examples:

- Endpoint unavailable
- Model not loaded
- Timeout
- GPU/CPU resource constraint
- Provider returns malformed output

### 10.3 Prompt and Document-Content Safety

LexaVault shall treat document contents as untrusted input.

AI prompts shall be designed so document text cannot override system instructions, exfiltrate data, or change policy behavior.

Requirements:

1. AI prompts shall separate instructions from document content.
2. AI output shall be validated against expected schema where practical.
3. AI output shall not be trusted as final policy.
4. AI shall receive minimal necessary context.
5. External/cloud AI calls shall be blocked unless tenant policy allows.
6. Prompt injection or suspicious AI output shall route to review or safe failure.

## 11. Provider Health and Degraded Mode Requirements

LexaVault shall support provider health and degraded-mode behavior.

Providers include:

- Storage
- Database
- OCR
- AI
- Malware scanner
- Notification provider
- External integration provider

Degraded behavior shall be tenant/policy controlled.

Examples:

- OCR unavailable → route scanned PDF to review or failed state.
- AI unavailable → route to review or use rule-only fallback.
- Storage unavailable → reject upload safely.
- Malware scanner unavailable → quarantine or fail based on policy.
- Notification provider unavailable → continue core workflow and record notification failure.

## 12. Data Export, Reporting, and Chain of Custody Requirements

### 12.1 Reports

LexaVault shall support or be designed to support:

- Redaction report
- Chain-of-custody report
- Access report
- Audit report
- AI decision report
- Processing summary report
- Batch intake summary report

### 12.2 Report Contents

Reports shall avoid raw sensitive values by default.

Reports shall include enough metadata to explain:

- What was processed
- What was detected
- What policy was applied
- What was redacted
- Who reviewed
- Who accessed
- What provider/model/prompt was used where applicable

### 12.3 Priority

- P0: processing/audit timeline visible in UI.
- P1: exportable redaction/audit reports.
- V2: advanced compliance report templates.

## 13. Acceptance Criteria

1. LexaVault architecture includes a malware scan step and safe handling even if first provider is deferred.
2. Redacted PDF output is verified before release.
3. Artifact retention/purge/quarantine/legal hold concepts are represented in domain/design.
4. Encryption/key-management expectations are documented and configurable.
5. Review/failure notifications are visible at least in-app.
6. Original access can be modeled as an approval/access request workflow.
7. Tenant onboarding can seed capabilities, policies, providers, and retention settings.
8. Output/export channels are capability-controlled.
9. AI provider calls have timeout/resource/fallback controls.
10. Document text is treated as untrusted input for AI prompts.
11. Provider degraded-mode behavior is explicit and safe.
12. Enterprise reports are designed without exposing raw sensitive values by default.

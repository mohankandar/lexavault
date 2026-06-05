# LexaVault V1 Capability Model Requirements

## 1. Purpose

LexaVault shall be designed as a capability-driven enterprise platform, not as one fixed workflow application.

Every major behavior shall be configurable by tenant, deployment mode, contract, package type, document type, policy, role, and provider configuration.

This capability model is foundational. All other LexaVault modules must use it when deciding whether a feature, action, workflow, provider, UI element, or API operation is allowed.

## 2. Core Principle

LexaVault shall not assume that every tenant uses every feature.

Examples:

- One tenant may allow manual upload only.
- Another tenant may require secure-folder batch intake.
- One tenant may use local AI models.
- Another may require customer-hosted model endpoint.
- One tenant may use cloud AI by contract.
- Another may prohibit all external AI.
- One tenant may permanently burn originals.
- Another may retain originals securely with elevated access.
- One tenant may require human review for every document.
- Another may require review only for low-confidence findings.
- One tenant may allow audit export.
- Another may allow audit viewing only.

## 3. Tenant Capability Profile

LexaVault shall maintain a Tenant Capability Profile for each tenant.

The profile shall include enabled/disabled capabilities, feature settings, deployment restrictions, provider permissions, workflow defaults, and contract/entitlement rules.

### 3.1 Capability Scope

Capabilities may apply at these levels:

1. Tenant level
2. Deployment mode level
3. Contract/subscription level
4. Package type level
5. Document type level
6. Entity type level
7. Role/permission level
8. Policy version level
9. Provider configuration level
10. Environment level

### 3.2 Capability Status

Capability status shall include:

- ENABLED
- DISABLED
- LOCKED_BY_DEPLOYMENT
- LOCKED_BY_CONTRACT
- PREVIEW
- DEPRECATED

## 4. Capability Categories

### 4.1 Intake Capabilities

LexaVault shall support configurable intake capabilities:

- Manual UI upload
- API intake
- Secure folder / watched folder intake
- Bulk batch intake
- Scanner intake
- SFTP intake
- Object storage drop-zone intake
- Manifest/control-file intake
- Barcode/QR-based package splitting
- Future email inbox intake
- Future webhook/case-system intake

### 4.2 Package Capabilities

LexaVault shall support configurable package capabilities:

- Single-document package
- Multi-document package
- Required document checklist
- Optional document rules
- Completeness validation
- Auto-submit package when complete
- Manual submit package
- Trigger/control-file processing
- Merge documents into one package
- Split batch into multiple packages
- Reopen package
- Reprocess package
- Package priority/SLA rules

### 4.3 Document Understanding Capabilities

LexaVault shall support configurable document understanding capabilities:

- Digital PDF text extraction
- Scanned PDF OCR
- Layout extraction
- Page-level text extraction
- Table extraction
- Barcode/QR recognition
- Language detection
- Unsupported document fallback
- OCR disabled fallback
- OCR provider selection
- Local OCR provider
- Customer-approved OCR provider
- Cloud OCR provider when allowed by tenant policy

### 4.4 AI Capabilities

AI is a first-class V1 capability. It is not deferred.

LexaVault shall support configurable AI capabilities:

- Local-first AI
- Ollama-compatible local provider
- Customer-hosted provider
- Cloud provider when contract allows
- AI provider disabled by policy for specific use cases
- Rule-assisted mode
- Document classification
- Entity validation
- Context validation
- Confidence scoring
- Explanation generation
- Prompt versioning
- Model registry
- AI decision logging
- AI provider health check
- AI timeout/retry policy
- Tenant AI data-retention policy

### 4.5 Detection Capabilities

LexaVault shall support configurable detection capabilities:

- Built-in rule detectors
- Tenant custom patterns
- Dictionary/list-based detection
- AI-assisted validation
- Finding confidence thresholds
- Finding suppression rules
- False-positive handling
- Duplicate finding merge
- Manual finding creation
- Document-type-specific detection
- Package-type-specific detection
- Entity-type-specific detection
- Risk scoring

### 4.6 Policy Capabilities

LexaVault shall support configurable policy capabilities:

- Tenant-level redaction policy
- Package-type policy
- Document-type policy
- Entity-type policy
- Confidence-based policy
- Role-based policy
- Review-required policy
- Auto-redaction policy
- Permanent-burn policy
- Original-retention policy
- Masking format policy
- Policy versioning
- Effective dates
- Reprocessing with new policy

### 4.7 Redaction Capabilities

LexaVault shall support configurable redaction capabilities:

- Permanent burn
- Masking
- True PDF redaction
- Visual overlay preview
- Coordinate-based redaction
- Text-based redaction
- Manual redaction boxes
- Redaction preview before final output
- Auto-redaction
- Review-approved redaction
- Redaction report/certificate
- Unsupported document fallback

### 4.8 Human Review Capabilities

LexaVault shall support configurable review capabilities:

- Review disabled
- Review always required
- Review required by policy
- Review required by low confidence
- Review required by unsupported document
- Review required by extraction/redaction failure
- Manual assignment
- Auto assignment
- Reviewer correction
- Add manual finding
- Reject false positive
- Request reprocess
- Escalation
- Dual approval later
- Review comments
- Review feedback capture for evaluation/training

### 4.9 Vault and Access Capabilities

LexaVault shall support configurable vault/access capabilities:

- Store redacted only
- Store original securely
- Delete original after redaction
- Quarantine original
- Retain original for configured duration
- Permanent burn-only mode
- Original access disabled
- Original access with elevated role
- Original access with approval request
- Redacted artifact default access
- Signed/controlled download
- View-only access
- Watermarked preview later
- Artifact expiration
- Artifact versioning
- Legal hold later

### 4.10 Audit and Compliance Capabilities

LexaVault shall support configurable audit/compliance capabilities:

- Basic audit view
- Detailed audit view
- Audit export
- Tenant audit view
- System audit view
- Chain-of-custody report
- Redaction report
- AI decision report
- Access report
- Policy change report
- Tamper-evident audit later
- Audit retention rules

### 4.11 Event and Workflow Capabilities

LexaVault shall support configurable workflow/event capabilities:

- In-process domain events
- Workflow timeline
- State transition history
- Idempotency keys
- Retry handling
- Manual replay later
- Dead-letter handling later
- Outbox pattern later
- Broker integration later
- External event publishing later

### 4.12 Training and Feedback Capabilities

LexaVault shall support configurable model-improvement capabilities:

- Human feedback capture
- Training disabled
- Dataset export disabled by default
- Tenant opt-in for evaluation/training
- Masked/tokenized feedback data
- Evaluation dataset preparation
- Dataset versioning later
- Model evaluation later
- Full training pipeline later
- Model deployment pipeline later

### 4.13 Integration and Output Capabilities

LexaVault shall support configurable outbound capabilities:

- Redacted artifact download
- Secure artifact view
- Export package metadata
- Export redaction report
- Export audit report
- Webhook callback later
- API status polling
- Batch output folder later
- Send result to external system later
- Derived package generation later


### 4.14 Cross-Cutting Enterprise Capabilities

LexaVault shall support configurable cross-cutting enterprise capabilities:

- Malware scanning enabled/disabled
- Quarantine enabled/disabled
- Redaction verification enabled/disabled
- Legal hold enabled/disabled
- Purge/delete enabled/disabled
- Original access request workflow enabled/disabled
- In-app notification enabled/disabled
- Email/webhook notification enabled/disabled later
- Audit/redaction report export enabled/disabled
- Chain-of-custody report enabled/disabled
- Customer-managed key support enabled/disabled later
- AI raw input/output retention enabled/disabled
- Dataset export enabled/disabled
- External output channel enabled/disabled

## 5. Capability Enforcement Requirements

1. WHEN a capability is disabled, THEN related backend operations shall be rejected safely.
2. WHEN a capability is disabled, THEN related UI actions shall not appear as normal available actions.
3. WHEN a user bypasses the UI and calls an API directly, THEN backend capability checks shall still enforce restrictions.
4. WHEN a provider capability is disabled, THEN LexaVault shall not call that provider.
5. WHEN external/cloud AI is disabled, THEN LexaVault shall not send documents, extracted text, prompts, findings, or metadata to external AI providers.
6. WHEN human review is disabled but a document requires review, THEN LexaVault shall follow tenant-configured fallback behavior.
7. WHEN original access is disabled, THEN original artifact APIs shall reject access.
8. WHEN audit export is disabled, THEN export UI/API shall be unavailable and backend-enforced.
9. WHEN a capability changes, THEN the change shall be audited.
10. WHEN a capability changes, THEN existing packages/documents shall not be silently reinterpreted without explicit reprocessing or migration.

## 6. Capability Data Model

LexaVault shall define domain concepts for:

- TenantCapabilityProfile
- Capability
- CapabilityStatus
- CapabilityScope
- CapabilityPolicy
- FeatureEntitlement
- ProviderConfiguration
- WorkflowConfiguration
- RetentionConfiguration
- AccessConfiguration
- IntakeChannelConfiguration
- AiProviderConfiguration

## 7. Acceptance Criteria

1. A tenant admin can view enabled and disabled tenant capabilities.
2. LexaVault can determine whether a user may perform an action based on tenant, role, policy, and capability.
3. Disabled capabilities are hidden or disabled in the UI.
4. Disabled capabilities are enforced by the API.
5. Capability changes are audited.
6. Capability configuration is considered in package intake, AI processing, redaction, review, vault access, and audit export.

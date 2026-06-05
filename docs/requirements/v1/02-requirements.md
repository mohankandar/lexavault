# LexaVault V1 Product Requirements

## 1. Product Overview

LexaVault is a tenant-configurable, local-first AI, enterprise document intelligence, redaction, secure vault, and compliance workflow platform.

LexaVault helps organizations ingest document packages, understand documents using AI-assisted processing, detect sensitive data, apply deterministic tenant policy, create actual redacted PDF artifacts, route uncertain or high-risk items to human review, store artifacts securely, and provide audited role-based access.

## 2. V1 Product Definition

LexaVault V1 shall support a working end-to-end real estate / mortgage / loan package demo and production-minded foundation.

The V1 product flow shall demonstrate:

1. User creates or receives a package.
2. User or system uploads one or more PDFs.
3. LexaVault stores the original securely.
4. LexaVault extracts text from digital PDFs or performs OCR for scanned PDFs.
5. LexaVault uses AI-assisted document intelligence from the beginning.
6. LexaVault detects sensitive data.
7. LexaVault validates/classifies findings with AI where configured.
8. LexaVault applies deterministic tenant policy.
9. LexaVault generates an actual redacted PDF.
10. LexaVault routes to review when policy, confidence, unsupported document, or failure requires it.
11. Reviewer approves/corrects findings when needed.
12. Redacted artifact becomes available for authorized access.
13. Original artifact remains secured and restricted by tenant policy.
14. Audit trail records major actions.
15. UI shows the product visibly through a basic vertical slice.

## 3. Target Customer and Demo Domain

The first V1 demo domain shall be real estate / mortgage / loan package processing.

Example package contents may include:

- Loan application
- Credit authorization
- Income document
- Identification document
- Closing/disclosure document
- Supporting financial document

Sensitive fields may include:

- SSN
- DOB
- Phone
- Email
- Address
- Account number
- Routing number
- Credit-card-like number
- FICO score
- Borrower/co-borrower names
- Custom tenant-defined patterns

## 4. Deployment Direction

V1 implementation shall optimize for:

- Local/demo deployment first
- On-prem-ready architecture from day one
- SaaS-ready tenant model from day one

LexaVault shall include `tenantId` on all tenant-owned records from the beginning, including local and on-prem deployments.

## 5. AI as Core Product Capability

AI is part of LexaVault V1 from the beginning.

LexaVault shall not treat AI as a future-only enhancement. However, AI providers must be local-first, pluggable, governed, and tenant-controlled.

V1 shall support AI-assisted document intelligence through provider abstractions.

Cloud AI shall not be required for V1.

Local/on-prem AI shall be the preferred enterprise posture.

## 6. Document Type Scope

V1 vertical slice shall support PDF only:

- Digital/text-based PDFs
- Scanned PDFs using OCR/document understanding provider

DOCX is not part of the first vertical slice and is a later capability.

Unsupported PDF cases shall fail safely or route to review.

## 7. Tenant Capability Model

LexaVault shall use the capability model defined in `01-capability-model.md`.

Every major feature shall be tenant/deployment/contract/policy configurable.

No service shall assume all features are globally enabled.

## 8. Core Domain Requirements

LexaVault shall model at minimum:

- Tenant
- TenantCapabilityProfile
- Package
- Document
- Artifact
- Page
- Finding
- Policy
- PolicyVersion
- PolicyDecision
- RedactionJob
- ReviewTask
- AccessRequest
- AuditRecord/AuditEvent mapping
- DomainEvent
- AIProvider
- ModelRegistryEntry
- PromptRegistryEntry
- AIDecisionLog
- FeedbackRecord

## 9. Package Intake Requirements

### 9.1 Multi-Channel Intake

LexaVault shall support multiple intake channels. These channels shall be configurable by tenant.

Supported or planned channels:

- Manual UI upload
- API intake
- Secure folder / watched folder intake
- Bulk batch intake
- Scanner intake
- SFTP intake
- Object storage drop-zone intake
- Manifest/control-file intake
- Barcode/QR-based package splitting
- Future email/webhook/external system adapters

### 9.2 P0 Intake Scope

The first vertical slice shall implement manual UI upload and backend API upload.

Batch/secure folder/scanner intake shall be included in requirements and architecture but may be implemented after the first slice.

### 9.3 Package Creation

Acceptance criteria:

1. Authorized users can create a package.
2. Package has tenantId, package type, status, source channel, and metadata.
3. Package creation publishes a domain event.
4. Package creation publishes an audit event.
5. Tenant capability controls whether manual/API intake is allowed.

### 9.4 Document Upload

Acceptance criteria:

1. Authorized users can upload PDFs to a package.
2. LexaVault validates file type, file size, checksum, and tenant access.
3. LexaVault stores original artifact securely.
4. LexaVault creates document and artifact records.
5. Upload failure produces a safe error and audit event.

## 10. Package and Document Workflow

### 10.1 Package States

Package states shall include:

- RECEIVED
- REGISTERING
- PROCESSING
- REVIEW_REQUIRED
- COMPLETED
- FAILED
- CANCELLED

### 10.2 Document States

Document states shall include:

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

### 10.3 State Transition Requirements

1. Invalid transitions shall be rejected.
2. Every transition shall be recorded in workflow timeline.
3. Every transition shall include actor/process, timestamp, correlationId, and reason.
4. Workflow shall be idempotent where possible.
5. Failed steps shall be retryable according to policy.
6. Manual overrides shall require authorization and audit.

## 11. Document Understanding Requirements

### 11.1 Digital PDF Extraction

LexaVault shall extract text from digital PDFs.

Acceptance criteria:

1. Text is extracted page by page.
2. Extracted text is stored as artifact or structured record.
3. Page metadata is recorded.
4. Extraction failures route to review or failed state based on policy.

### 11.2 Scanned PDF OCR

LexaVault shall support scanned PDF processing through OCR/document understanding provider.

Acceptance criteria:

1. OCR provider is selected by tenant/deployment configuration.
2. Local/on-prem OCR provider is supported or pluggable.
3. Cloud OCR is not required.
4. OCR output includes text and coordinates where available.
5. OCR failure routes to review or failed state based on tenant policy.

### 11.3 Layout Extraction

LexaVault shall store layout/coordinate information when available.

Coordinates shall be used for highlighting findings and PDF redaction where possible.

## 12. AI and Document Intelligence Requirements

### 12.1 AI Provider Modes

LexaVault shall support AI provider modes:

- LOCAL_MODEL
- CUSTOMER_PROVIDER
- CLOUD_PROVIDER
- RULE_ASSISTED
- DISABLED_BY_POLICY for specific capabilities only

AI as a product capability is part of V1. Provider usage is tenant-controlled.

### 12.2 Local Model Requirement

LexaVault shall support an Ollama-compatible local model provider through provider-neutral interfaces.

Acceptance criteria:

1. Local provider endpoint is configurable.
2. Model name/tag is configurable.
3. Timeout/retry is configurable.
4. Provider health can be checked.
5. Provider failure fails safely or routes to review.

### 12.3 AI Tasks

AI-assisted tasks shall include:

- Document classification
- Sensitive finding validation
- Context explanation
- Confidence scoring
- Review assistance
- Optional extraction of domain-specific fields

### 12.4 AI Boundaries

1. AI shall not directly decide final redaction policy.
2. Policy engine shall make deterministic decisions.
3. AI output shall be treated as evidence/input.
4. Every AI-assisted decision shall be traceable.

## 13. Sensitive Data Detection Requirements

### 13.1 Rule Detection

LexaVault shall support deterministic rule detection for:

- SSN
- Email
- Phone
- DOB/date context
- Account number
- Routing number
- Credit-card-like number
- FICO score
- Custom tenant patterns

### 13.2 AI-Assisted Validation

LexaVault shall use AI-assisted validation where enabled by tenant/provider policy.

AI validation shall return:

- Suggested entity type
- Confidence
- Explanation
- Provider/model/prompt metadata
- Review recommendation if uncertain

### 13.3 Finding Resolver

LexaVault shall resolve detector outputs into final findings.

Resolver responsibilities:

- Merge duplicates
- Preserve detector source information
- Assign final confidence
- Mark review-required findings
- Preserve traceability

## 14. Policy Engine Requirements

### 14.1 Deterministic Policy Evaluation

Policy engine shall decide:

- REDACT
- MASK
- ALLOW
- IGNORE
- REVIEW_REQUIRED

Policy decisions shall be deterministic, versioned, and auditable.

### 14.2 Tenant Policy Configuration

Policies shall support:

- Entity type
- Package type
- Document type
- Confidence threshold
- Redaction action
- Review requirement
- Original retention behavior
- Permanent burn behavior
- Role-based access behavior
- Custom patterns

### 14.3 Policy Versioning

1. Policies shall be versioned.
2. Policy decisions shall reference policy version.
3. Policy changes shall not rewrite historical audit.
4. Reprocessing with new policy creates new processing history.

## 15. Redaction Requirements

### 15.1 Actual Redacted PDF Required

V1 shall produce an actual redacted PDF artifact for supported PDFs.

Detection metadata alone is not sufficient.

### 15.2 Redaction Behavior

LexaVault shall support:

- Permanent redaction/burn
- Masking
- Redaction preview
- Review-approved redaction
- Tenant-configured original retention behavior

### 15.3 Supported Redaction Scope

P0:

- PDF redaction for supported digital/scanned PDFs where text/layout is available.

P1:

- DOCX redaction
- Advanced redaction certificate/report
- Advanced conditional unmasking

### 15.4 Failure Handling

If redaction cannot be safely completed, LexaVault shall route the document to review or failed state based on tenant policy. It shall not release unsafe artifacts.

## 16. Artifact Retention and Vault Requirements

### 16.1 Default Artifact Retention

Default tenant behavior shall be:

- Store original securely.
- Expose redacted artifact by default.
- Restrict original access.
- Audit every original access attempt.

### 16.2 Tenant-Configurable Modes

LexaVault shall support tenant-configurable modes:

- Secure original retention
- Permanent burn-only
- Original deletion after configured period
- Original quarantine
- Review-only before release
- Hybrid behavior by document/entity/package type

### 16.3 Vault Registration

Completed artifacts shall be registered in vault with:

- TenantId
- PackageId
- DocumentId
- Artifact type
- Storage reference
- Checksum
- Classification
- Retention status
- Access policy

## 17. Human Review Requirements

### 17.1 Review Trigger

Review shall be triggered when:

- Tenant policy requires review.
- Confidence is below threshold.
- AI/OCR/detection conflict exists.
- Document is unsupported.
- Redaction fails.
- Original access request requires approval.
- User manually sends to review.

Default behavior: review only when needed.

Tenant policy may require review always.

### 17.2 Review Workspace

Reviewer shall be able to:

- View document preview.
- View findings.
- See AI confidence/explanation.
- See policy decision reason.
- Accept finding.
- Reject false positive.
- Correct entity type.
- Add manual finding.
- Request reprocessing.
- Approve redacted artifact.
- Escalate if required.

### 17.3 Feedback Capture

Reviewer actions shall be captured as feedback for future evaluation/training preparation.

## 18. Secure Access Requirements

### 18.1 Role-Based Access

LexaVault shall enforce role-based access for:

- Package viewing
- Document viewing
- Original artifact access
- Redacted artifact download
- Review actions
- Policy administration
- AI provider administration
- Audit access

### 18.2 Tenant Isolation

All tenant-owned records shall include tenantId and enforce tenant isolation at API and data access layers.

### 18.3 Original Access

Original access shall be denied by default unless tenant policy and role allow it.

Original access may require:

- Elevated permission
- Approval request
- Justification
- Audit record

## 19. Audit and Compliance Requirements

LexaVault shall audit:

- Package created
- Document uploaded
- Original artifact stored
- Text extraction requested/completed/failed
- OCR executed
- AI call executed
- Finding detected
- Policy evaluated
- Redaction completed/failed
- Review task created
- Review action performed
- Vault registration completed
- Artifact viewed/downloaded
- Original access requested/approved/denied
- Tenant capability changed
- Policy changed
- AI provider/model/prompt changed
- Audit export performed

Audit record shall include tenantId, actor, action, resource, outcome, timestamp, correlationId, and safe metadata.

## 20. Event Requirements

LexaVault shall define domain events for significant workflow changes.

Initial implementation may use in-process domain events.

Architecture shall not block future outbox or broker support.

Events shall include:

- PackageReceived
- DocumentUploaded
- OriginalArtifactStored
- TextExtractionCompleted
- DetectionCompleted
- PolicyEvaluated
- RedactionCompleted
- ReviewRequired
- ReviewCompleted
- VaultRegistered
- ReadyForAccess
- ArtifactAccessed

## 21. UI Requirements Summary

LexaVault shall have full UI requirements, but the first implementation shall deliver a basic visible UI slice.

Required UI areas:

- Login/auth entry
- Dashboard
- Package upload
- Package list
- Package detail
- Document viewer
- Review workspace
- Vault/artifact access
- Audit log
- Admin policy configuration
- AI/provider/model configuration
- Tenant capability configuration

UI shall be role-aware and capability-aware.

## 22. API Requirements Summary

LexaVault shall expose REST APIs with OpenAPI documentation for:

- Packages
- Documents
- Artifacts
- Findings
- Review tasks
- Policies
- AI providers/models/prompts
- Audit events
- Tenant capabilities
- Access requests

## 23. Security Requirements

1. No raw sensitive data in logs.
2. Secrets externalized.
3. Tenant isolation enforced.
4. Role-based authorization enforced.
5. Original artifacts restricted.
6. Cloud AI disabled unless tenant policy allows it.
7. Safe errors only.
8. Audit critical actions.
9. Storage path safety enforced.
10. Local/on-prem deployment does not require external AI.


## 23A. Tenant Authentication, UI Login, and Identity Provider Requirements

LexaVault shall implement tenant-aware authentication and authorization as defined in `08-authentication-requirements.md`.

LexaVault shall support local/demo login for product demos and development, OIDC/JWT enterprise login for production deployments, and API key/client authentication for system-to-system intake.

LexaVault shall support customer-approved identity providers using standard protocols. Common examples include Okta, Microsoft Entra ID/Azure AD, Keycloak, Auth0, Ping Identity, and other OIDC-compatible providers.

LexaVault architecture shall support SAML SSO where required by customer contract, but SAML is not required for the first vertical slice unless explicitly approved.

Authentication shall identify the user or client. Tenant resolution shall determine the active tenant context. Authorization shall determine what the user/client can do within that tenant based on role, capability, policy, and resource ownership.

LexaVault shall define and enforce:

- TenantResolver
- TenantContext
- TenantAccessValidator
- Role/claim mapping
- Tenant membership validation
- API key/client-to-tenant mapping
- UI tenant selection where needed
- Capability-aware UI navigation

LexaVault shall not trust tenantId from request body alone. Any tenantId in request body, path, token, subdomain, or API key mapping shall be validated against the authenticated principal and allowed TenantContext.

## 24. Deployment Requirements

LexaVault shall support:

- Local/demo deployment
- On-prem-ready deployment
- SaaS-ready architecture

Deployment shall support:

- Database configuration
- Storage provider configuration
- Local AI/Ollama configuration
- OCR provider configuration
- Security configuration
- Secrets management
- Containerized deployment
- Observability

## 24A. Cross-Cutting Enterprise Requirements

LexaVault shall follow the cross-cutting enterprise requirements defined in `09-cross-cutting-enterprise-requirements.md`.

The architecture shall explicitly account for:

- Malware/content scanning before document processing where enabled.
- Redaction quality verification before releasing redacted PDFs.
- Retention, purge, quarantine, and legal hold concepts.
- Key management and encryption configuration.
- In-app notification/failure visibility and future notification channels.
- Access request workflow for original/elevated access.
- Tenant onboarding and tenant lifecycle.
- Output/export channel configuration.
- AI timeout, resource, provider health, and degraded-mode controls.
- Prompt/document-content safety for AI.
- Enterprise reporting and chain-of-custody readiness.

These concerns may not all be implemented in the first vertical slice, but the domain model and architecture shall not block them.

## 25. V1 Non-Goals

The following are not required in the first implementation:

- Full RAG/Q&A
- Full custom training pipeline
- Continuous retraining
- Full Kafka/SQS/RabbitMQ broker integration
- Complex multi-step approval chains
- Full DOCX redaction
- Billing/subscription
- Multi-region SaaS
- Marketplace plugin system

## 26. V1 Readiness Acceptance Criteria

LexaVault V1 is ready when:

1. User can create/upload a real estate/mortgage/loan package.
2. User can upload PDF documents.
3. Original artifacts are stored securely.
4. Digital/scanned PDF text can be extracted through configured provider.
5. AI-assisted document intelligence is part of the flow.
6. Sensitive findings are detected.
7. Tenant policy is applied deterministically.
8. Actual redacted PDF artifact is produced.
9. Review is triggered when required.
10. Reviewer can approve/correct findings.
11. Redacted artifact can be viewed/downloaded.
12. Original access is restricted and audited.
13. Tenant capability model controls optional behavior.
14. Audit trail records major actions.
15. UI shows the product end-to-end.
16. Local/demo deployment works.
17. On-prem architecture is supported.
18. SaaS tenant model is present.
19. Redacted PDF artifacts are verified before release.
20. Enterprise cross-cutting requirements are represented in the architecture, including malware scanning, retention/purge, access requests, AI safety controls, and tenant onboarding.


## Implementation Naming Note

Business language may continue to use the term `package`. Java implementation should not create a domain class named `Package`; use `DocumentPackage` for the package aggregate unless application design chooses a better explicit name.

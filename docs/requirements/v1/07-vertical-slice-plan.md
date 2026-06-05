# LexaVault V1 Initial Vertical Slice Plan

## 1. Purpose

The full requirements describe the V1 product direction, but Kiro shall not implement everything in one pass.

The first implementation must create a visible end-to-end product slice.

## 2. First Slice Goal

Build the smallest production-minded flow that proves LexaVault as an AI-assisted document redaction and secure vault product.

## 3. First Slice Scenario

A real estate/mortgage/loan document package is manually uploaded through the UI. The package contains a PDF. LexaVault stores the original securely, extracts text/OCR, uses AI-assisted document intelligence, detects sensitive fields, applies tenant policy, creates an actual redacted PDF, routes to review if required, and allows authorized download of the redacted artifact with audit trail.

## 4. First Slice Included Capabilities

P0 first slice shall include:

1. Default tenant seed
2. Tenant capability profile seed
3. Manual UI upload
4. Package creation
5. PDF document upload
6. Original artifact storage
7. Digital PDF text extraction
8. Scanned PDF OCR through provider abstraction
9. Local AI/Ollama-compatible provider abstraction
10. Basic AI-assisted validation/classification
11. Rule detection for SSN, email, phone, DOB context
12. Finding resolver
13. Simple tenant policy
14. Actual redacted PDF output
15. Review required based on policy/confidence/failure
16. Basic review UI/API
17. Redacted artifact download
18. Original access restricted
19. Redaction verification before release
20. Audit trail
21. Basic dashboard/package list/package details/document viewer
22. In-app visibility for review/failure notifications

## 5. First Slice Deferred But Designed

The following shall be designed but not necessarily implemented in first slice:

- Secure folder batch intake
- Scanner intake
- API intake beyond basic upload API
- Full policy admin UI
- Full AI governance UI
- Full model registry UI
- Full prompt registry UI
- Audit export
- Outbox pattern
- Broker integration
- DOCX redaction
- Full training pipeline
- SaaS deployment automation

## 6. Recommended Implementation Units

### Unit 1: Project foundation and module structure

Create LexaVault backend/frontend structure.

Backend modules:

- lexavault-domain
- lexavault-application
- lexavault-api
- lexavault-infrastructure
- lexavault-ai
- lexavault-agent
- lexavault-redaction
- lexavault-worker

Frontend:

- lexavault-ui

Add dependency rules.

### Unit 2: Domain model and tenant capability foundation

Implement:

- Tenant
- TenantCapabilityProfile
- Package
- Document
- Artifact
- Finding
- Policy
- ReviewTask
- Workflow timeline
- Core enums

### Unit 3: Package and document intake

Implement:

- Create package API
- Upload PDF API
- Store original artifact
- Create document/artifact records
- Audit package/document actions
- Basic package upload UI

### Unit 4: Document understanding

Implement:

- Text extraction interface
- OCR/document understanding provider interface
- Digital PDF extraction
- Scanned PDF provider abstraction
- Processing status transitions

### Unit 5: AI provider foundation

Implement:

- AI provider interfaces
- Local/Ollama-compatible provider adapter
- AI decision metadata capture
- Basic AI validation/classification flow
- AI disabled/failure fallback behavior

### Unit 6: Detection and finding resolver

Implement:

- Rule detectors for SSN/email/phone/DOB context
- AI-assisted validation where configured
- Finding resolver
- Finding persistence
- Findings UI panel

### Unit 7: Policy engine

Implement:

- Seeded tenant policy
- Policy evaluation
- Policy decision persistence
- Review trigger logic

### Unit 8: Redaction engine

Implement:

- PDF redaction interface
- Actual redacted PDF generation
- Redacted artifact storage
- Redaction verification step
- Redaction failure handling

### Unit 9: Human review

Implement:

- Review task creation
- Review queue
- Basic review screen
- Accept/reject/correct finding
- Approve redacted artifact
- Feedback capture

### Unit 10: Vault/access and audit

Implement:

- Redacted artifact access
- Original access restriction
- Download API
- Audit timeline UI
- Access audit

### Unit 11: Demo hardening

Implement:

- Demo seed data
- Sample package/document
- Local/demo compose
- Basic docs
- Build verification

## 7. First Slice Acceptance Criteria

The first slice is complete when:

1. User can open UI.
2. User can log in through local/demo login and resolve tenant context.
2. User can create a package.
3. User can upload PDF.
4. Original artifact is stored.
5. Text/OCR processing runs through provider abstraction.
6. AI-assisted step is part of processing.
7. Sensitive findings are created.
8. Policy decisions are created.
9. Actual redacted PDF is generated.
10. Review is created when required.
11. Reviewer can approve/correct.
12. User can download redacted PDF.
13. Original access is restricted.
14. Audit timeline shows major actions.
15. Local/demo deployment works.

## 8. Kiro Instruction

Kiro shall not implement all V1 requirements in one pass.

Kiro shall first produce:

1. Application design
2. API design
3. UI design
4. Domain model design
5. Unit-of-work plan

Kiro shall wait for review before code generation.


## Implementation Naming Note

Business requirements may continue to use the word `package`, but Java implementation should avoid a domain class named `Package` because of `java.lang.Package` confusion. Prefer `DocumentPackage` for the package aggregate.

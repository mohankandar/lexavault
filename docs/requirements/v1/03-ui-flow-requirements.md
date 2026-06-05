# LexaVault V1 UI Flow Requirements

## 1. Purpose

LexaVault UI shall make the product visible from the first implementation slice.

The UI does not need to implement every administrative function in the first slice, but requirements must define the full V1 UI direction so APIs and backend workflows support real user flows from the beginning.

## 2. UI Principles

1. UI shall be role-aware.
2. UI shall be tenant-aware.
3. UI shall be capability-aware.
4. Disabled tenant capabilities shall not appear as normal actions.
5. Backend shall still enforce capability and authorization even if UI hides actions.
6. UI shall make workflow status visible.
7. UI shall make AI confidence and policy reason visible where useful.
8. UI shall avoid exposing raw sensitive values unless authorized and policy allows it.
9. UI shall present redacted artifact as the default view.
10. Original artifact access shall be restricted and explicit.

## 3. Required Navigation Areas

LexaVault UI shall include requirements for:

- Login/auth entry
- Dashboard
- Package upload
- Batch/secure intake monitor
- Package list
- Package details
- Document viewer
- Review workspace
- Vault/artifact access
- Audit log
- Admin policy configuration
- AI provider/model/prompt configuration
- Tenant capability configuration
- User/role administration
- System/provider health


## 3A. Login and Tenant Selection UI

LexaVault UI shall support login flows defined in `08-authentication-requirements.md`.

UI login requirements:

1. Local/demo login screen for development and demos.
2. Enterprise SSO login entry for OIDC-compatible providers such as Okta, Microsoft Entra ID/Azure AD, Keycloak, Auth0, Ping Identity, or customer-approved providers.
3. Tenant selection screen when a user has access to multiple tenants.
4. Role-aware navigation after login.
5. Capability-aware navigation after login.
6. Safe unauthorized and forbidden pages.
7. Session expiration handling.

The UI shall not allow a user to freely choose any tenantId. Tenant selection shall be limited to tenants authorized for the authenticated principal.


## 4. First UI Vertical Slice

The first implemented UI slice shall include:

1. Dashboard summary.
2. Package upload screen.
3. Package list.
4. Package detail screen.
5. Document viewer with redacted/original authorization behavior.
6. Findings panel.
7. Basic review actions.
8. Redacted artifact download.
9. Basic audit timeline.

This is required because LexaVault must be visually demonstrable.

## 5. Dashboard

Dashboard shall show:

- Total packages
- Packages processing
- Packages requiring review
- Packages completed
- Failed packages/documents
- Recent uploads
- Review queue summary
- Recent audit actions
- Provider health summary
- AI/OCR availability status
- Storage health status

Dashboard data shall be tenant-scoped unless the user has system/admin permissions.

## 6. Package Upload Screen

Package upload screen shall support:

- Create new package
- Select package type
- Enter external reference ID
- Enter source/channel metadata
- Drag-and-drop PDF upload
- Browse file upload
- Show selected files
- Validate file type
- Validate file size
- Show upload progress
- Submit package
- Display upload result
- Link to package details

Capability behavior:

- Manual upload UI shall be hidden/disabled if manual intake capability is disabled.
- PDF upload shall be enabled for V1.
- DOCX upload shall be hidden/disabled unless capability is enabled later.

## 7. Batch/Secure Intake Monitor

Batch intake monitor shall be defined for future or P1 implementation.

It shall show:

- Configured intake channels
- Last poll/scan time
- Files found
- Packages created
- Rejected files
- Quarantined files
- Batch status
- Error details safe for display

## 8. Package List

Package list shall support:

- Search by package ID, name, external reference
- Filter by status
- Filter by package type
- Filter by source channel
- Filter by date range
- Filter by review required
- Sort by date/status/priority
- Open package detail

## 9. Package Details

Package details shall show:

- Package metadata
- Package status
- Workflow timeline
- Document list
- Findings summary
- Review status
- Redaction status
- Artifact list
- Audit summary
- Available actions based on role and capability

Actions may include:

- Upload additional document
- Submit/start processing
- Reprocess
- Open review
- View redacted artifact
- Request original access
- View audit timeline

## 10. Document Viewer

Document viewer shall support:

- Display redacted PDF as default.
- Display original PDF only if authorized.
- Page navigation.
- Zoom/pan.
- Finding highlights where coordinates are available.
- Finding panel toggle.
- Download redacted artifact.
- Request original access where allowed.
- Unsupported preview message when document cannot be displayed.

The UI shall clearly label whether the user is viewing original, redacted, preview, or review artifact.

## 11. Findings Panel

Findings panel shall show:

- Entity type
- Masked/redacted value
- Page number
- Confidence
- Detection source
- AI explanation where available
- Policy decision
- Review status
- Actions based on role

Actions may include:

- Accept
- Reject
- Correct
- Add note
- Add manual finding
- Jump to page/location

## 12. Review Workspace

Review workspace is a core V1 UI.

Layout requirement:

- Left: document preview/viewer
- Right: findings/review panel
- Top: package/document status and metadata
- Bottom/action area: approve, reprocess, escalate, download preview where allowed

Reviewer shall be able to:

1. View findings and confidence.
2. See AI explanation.
3. See policy decision reason.
4. Accept finding.
5. Reject false positive.
6. Correct finding/entity type.
7. Add manual finding.
8. Request reprocessing.
9. Approve redacted artifact.
10. Escalate review.
11. Add comments.

Review actions shall be audited.

## 13. Vault/Artifact Access UI

Artifact UI shall show:

- Redacted artifact
- Original artifact availability indicator
- Access restrictions
- Retention status
- Download action if allowed
- Original access request action if allowed
- Access history summary where permitted

Original artifact shall not be casually displayed.

## 14. Audit UI

Audit UI shall support:

- Search audit events
- Filter by tenant where authorized
- Filter by package/document
- Filter by actor
- Filter by action
- Filter by outcome
- Filter by date range
- View audit details
- Export if capability allows

Audit export is capability-controlled.

## 15. Admin Policy UI

Policy UI shall support:

- View policy versions
- Create/update policy draft
- Configure entity rules
- Configure confidence thresholds
- Configure review thresholds
- Configure redaction mode
- Configure original retention behavior
- Configure custom patterns
- Activate/deactivate policy
- View policy history

Full policy UI may be P1, but backend and model must support it.

## 16. AI Governance UI

AI governance UI shall support:

- View AI mode for tenant
- Configure local model provider
- Configure Ollama-compatible endpoint
- View model registry
- View prompt registry
- View AI decision logs
- Enable/disable providers according to role/capability
- Provider health/status
- Configure cloud provider only if tenant/contract allows it

Full AI governance UI may be P1, but the product requirements and backend model must support it.

## 17. Tenant Capability UI

Tenant capability UI shall support:

- View enabled capabilities
- View disabled/locked capabilities
- Explain why a capability is locked
- Configure tenant-level capabilities if authorized
- Audit capability changes

## 18A. Cross-Cutting UI Requirements

UI shall support or be designed to support:

- Malware/quarantine status indicators.
- Redaction verification status.
- Retention/legal hold indicators.
- In-app notifications for review, failure, approval, and access-request events.
- Original/elevated access request flow.
- Tenant onboarding/admin setup flow.
- Provider health/degraded-mode indicators.
- Output/export actions where capability allows.
- Chain-of-custody/redaction report access where capability allows.

These UI areas may be implemented incrementally, but the first UI design shall not block them.

## 18. UI Acceptance Criteria

1. User can complete first visible flow from package upload to redacted artifact download.
2. Reviewer can see and act on review-required findings.
3. UI hides or disables actions not allowed by capability/role.
4. Backend still rejects unauthorized or disabled actions.
5. UI shows processing status clearly.
6. UI shows AI confidence/explanation where available.
7. UI never exposes raw sensitive values unless authorized and policy allows it.
8. UI defaults to redacted artifact access.

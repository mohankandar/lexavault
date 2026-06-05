# LexaVault V1 Tenant Authentication and UI Login Requirements

## 1. Purpose

LexaVault shall support tenant-aware authentication and authorization for local/demo, on-prem, and SaaS-ready deployments.

Authentication identifies the user or client. Tenant resolution determines which tenant context the authenticated principal is acting under. Authorization determines what the principal can do within that tenant based on role, policy, and tenant capabilities.

This document makes login, identity provider integration, tenant resolution, role mapping, and capability enforcement explicit so LexaVault does not treat login as a simple username/password screen.

## 2. Authentication Principles

1. LexaVault shall support enterprise identity providers without hardcoding one vendor.
2. LexaVault shall support local/demo login for product demos and development.
3. LexaVault shall support OIDC/JWT-ready enterprise authentication for production deployments.
4. LexaVault shall support API key or client credential authentication for system-to-system intake.
5. LexaVault shall support SAML architecture where required by customer contract, but SAML is not required for the first vertical slice unless specifically approved.
6. LexaVault shall not trust tenantId from request body alone.
7. Every authenticated request shall resolve a TenantContext before tenant-owned operations are executed.
8. Every authorization decision shall consider tenant, role, capability, policy, and resource ownership.

## 3. Supported Login and Authentication Modes

### 3.1 Local/Demo Login

Local/demo login is required for development and product demos.

Requirements:

1. LexaVault shall support seeded demo users.
2. Seeded demo users shall include at minimum admin, reviewer, viewer, and auditor personas.
3. Local/demo login shall resolve a seeded tenant.
4. Local/demo login shall not be the insecure production default.
5. Local/demo login shall clearly be controlled by deployment mode/configuration.

Example demo personas:

- Tenant Admin
- Intake User
- Reviewer
- Vault Viewer
- Auditor

### 3.2 OIDC/JWT Enterprise Login

OIDC/JWT enterprise login is the preferred production authentication model.

LexaVault shall support customer-approved OIDC-compatible identity providers.

Common examples include:

- Okta
- Microsoft Entra ID / Azure AD
- Keycloak
- Auth0
- Ping Identity
- Customer-approved OIDC provider

Requirements:

1. LexaVault shall validate JWT/OIDC tokens using configured issuer, audience, keys, and claims.
2. LexaVault shall map token claims/groups to LexaVault roles.
3. LexaVault shall resolve tenant context from configured strategy.
4. LexaVault shall reject invalid, expired, or untrusted tokens.
5. LexaVault shall not require any one identity provider vendor.

### 3.3 Customer Identity Provider for On-Prem

On-prem customers may use their own identity provider.

Requirements:

1. On-prem deployment may use customer-controlled OIDC/JWT provider.
2. Tenant may be fixed by deployment configuration in single-tenant on-prem mode.
3. Roles/groups may be mapped from customer identity provider claims to LexaVault roles.
4. Customer IdP configuration shall be externalized.
5. No cloud identity provider shall be required for on-prem deployment.

### 3.4 SAML SSO

Some enterprise customers may require SAML.

Requirements:

1. LexaVault architecture shall not block SAML SSO.
2. SAML support may be P1 or customer-driven unless required for an early pilot.
3. SAML integration shall map authenticated principal, groups, and tenant context into the same LexaVault TenantContext model used by OIDC/JWT.
4. SAML shall not be hardcoded into the domain model.

### 3.5 API Key / Client Credential Authentication

API key or client credential authentication shall be supported for system-to-system scenarios.

Use cases:

- API intake
- Secure folder/batch integration agent
- Scanner integration
- External system package submission
- Future callbacks/webhooks

Requirements:

1. API key/client identity shall map to tenant.
2. API key/client identity shall map to source system.
3. API key/client identity shall define allowed intake channels and operations.
4. API key/client identity shall not grant UI login.
5. API key/client actions shall be audited.
6. API keys/secrets shall not be stored in plaintext.

### 3.6 Multi-Tenant User Selection

For SaaS-ready deployments, a user may belong to more than one tenant.

Requirements:

1. LexaVault architecture shall support a user having membership in multiple tenants.
2. If a user has access to multiple tenants, LexaVault may require active tenant selection after login.
3. Active tenant selection shall be validated against user membership.
4. Active tenant shall be included in TenantContext.
5. This may be implemented after the first vertical slice, but architecture shall not block it.

## 4. Tenant Resolution Strategies

LexaVault shall support or be designed to support multiple tenant resolution strategies.

Strategies:

1. CONFIG — fixed tenant from deployment configuration for local/demo or single-tenant on-prem.
2. JWT_CLAIM — tenant resolved from OIDC/JWT claim.
3. API_KEY — tenant resolved from API key/client registration.
4. SUBDOMAIN — tenant resolved from SaaS subdomain.
5. PATH — tenant resolved from request path where appropriate.
6. USER_SELECTION — tenant resolved from authenticated user's selected active tenant.
7. ISSUER_MAPPING — tenant resolved from identity provider issuer/client mapping.

V1 first implementation shall support CONFIG for local/demo/on-prem-ready flow and should support JWT_CLAIM or API_KEY where needed by the first slice.

SaaS strategies such as SUBDOMAIN, PATH, USER_SELECTION, and ISSUER_MAPPING shall be designed for but may be implemented later.

## 5. Tenant Context

After authentication and tenant resolution, LexaVault shall create a TenantContext.

TenantContext shall include:

- Tenant ID
- Tenant code/name
- Deployment mode
- Authenticated principal
- Principal type: user, service, system
- Principal ID
- Principal display name where available
- Roles
- Permissions
- Tenant capability profile
- Tenant policy references
- Source channel where applicable
- Correlation ID

Every tenant-owned API operation shall enforce TenantContext.

## 6. Role and Claim Mapping

LexaVault shall support configurable mapping from identity provider claims/groups to LexaVault roles.

LexaVault roles include:

- System Admin
- Tenant Admin
- Intake User
- Reviewer
- Vault Viewer
- Auditor

Requirements:

1. Role mapping shall be tenant-configurable where needed.
2. Token roles/groups shall not be blindly trusted without mapping.
3. Role mapping changes shall be audited.
4. Missing role mapping shall fail safely.
5. Role mapping shall support on-prem customer IdP differences.

## 7. UI Login Requirements

The UI shall support these login patterns:

1. Local/demo login screen.
2. Enterprise SSO login entry.
3. Tenant selection screen where required.
4. Role-aware navigation after login.
5. Capability-aware navigation after login.
6. Safe logout.
7. Session expiration handling.
8. Unauthorized/forbidden screens.

### 7.1 Local/Demo Login UI

Local/demo login UI shall support:

- Email/username
- Password or demo shortcut when allowed
- Demo tenant context
- Demo roles/personas
- Clear indication that it is local/demo mode

### 7.2 Enterprise SSO Login UI

Enterprise login UI shall support:

- "Sign in with your organization"
- Redirect to configured identity provider
- Error handling for failed authentication
- Tenant resolution after login
- Tenant selection if multiple tenant memberships exist

### 7.3 Tenant Selection UI

Tenant selection UI shall show only tenants the authenticated user is allowed to access.

Selection shall create active tenant context for the session.

## 8. Authorization Requirements

LexaVault shall enforce:

1. Tenant isolation on every tenant-owned record.
2. Role-based authorization within tenant context.
3. Capability-based authorization for optional product features.
4. Policy-based authorization for artifact access.
5. Restricted original artifact access.
6. Reviewer-only review actions.
7. Tenant-admin-only policy/capability configuration.
8. Auditor/admin-only audit access.
9. System/client-only API intake behavior where applicable.

## 9. Tenant Context Enforcement

LexaVault shall not rely on UI-provided tenantId alone.

Requirements:

1. If request contains tenantId, backend shall validate it against authenticated TenantContext.
2. If request path contains tenantId, backend shall validate it against authenticated TenantContext.
3. If JWT contains tenantId, backend shall validate that the tenant is active and allowed.
4. If API key maps to tenantId, request tenantId must match that mapping.
5. If tenant cannot be resolved, request shall fail safely.
6. Cross-tenant access attempts shall be denied and audited where appropriate.

## 10. IDP Boundary

IDP framework may provide authentication foundation:

- JWT validation
- API key mode
- Local/demo security mode
- 401/403 handling
- Permit paths
- Security fail-closed behavior

LexaVault shall own tenant-specific behavior:

- TenantResolver
- TenantContext
- TenantAccessValidator
- Tenant membership
- Tenant capability loading
- LexaVault role mapping
- UI tenant selection
- Tenant-specific provider/IdP configuration

## 11. Audit Requirements

LexaVault shall audit:

- Login success where available
- Login failure where available
- Tenant context selected
- API key/client authentication
- Cross-tenant access denied
- Role mapping changed
- IdP/provider configuration changed
- Tenant membership changed
- Attempted use of disabled capability
- Original artifact access attempt

## 12. Acceptance Criteria

1. WHEN a user logs in through local/demo mode, THEN LexaVault resolves the seeded tenant and demo roles.
2. WHEN a user logs in through OIDC/JWT, THEN LexaVault validates the token and resolves tenant context using configured strategy.
3. WHEN a customer uses Okta or another OIDC provider, THEN LexaVault can integrate through standard OIDC/JWT configuration rather than vendor-specific domain logic.
4. WHEN an API client calls intake APIs, THEN LexaVault maps the API key/client to tenant, source system, and allowed capabilities.
5. WHEN a user belongs to multiple tenants, THEN LexaVault supports active tenant selection or tenant resolution strategy.
6. WHEN a request includes tenantId, THEN LexaVault validates that the authenticated principal can act under that tenant.
7. WHEN authentication succeeds, THEN UI navigation reflects roles and tenant capabilities.
8. WHEN authorization fails, THEN LexaVault returns a safe 401/403 and audits the attempt where appropriate.

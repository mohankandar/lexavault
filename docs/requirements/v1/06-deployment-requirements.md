# LexaVault V1 Deployment Requirements

## 1. Purpose

LexaVault shall support local/demo deployment first, while maintaining on-prem-ready architecture and SaaS-ready tenant model from day one.

## 2. Deployment Modes

LexaVault shall support:

- LOCAL_DEMO
- ON_PREM
- SAAS

## 3. Local/Demo Deployment

Local/demo deployment shall support:

- Local or containerized database
- Local filesystem/object storage
- Seeded default tenant
- Seeded roles/users where practical
- Seeded redaction policy
- Local AI/Ollama-compatible provider
- Local OCR/document understanding provider or mock provider
- Docker Compose
- Visible UI flow
- Demo sample real estate/mortgage/loan PDF

Local/demo shall be suitable for product demonstration.

## 4. On-Prem Deployment

On-prem deployment shall support:

- Customer-controlled database
- Customer-controlled storage
- Customer-controlled identity provider
- Customer-controlled secrets
- Local or customer-approved AI model endpoint
- Local or customer-approved OCR provider
- No required external cloud AI calls
- Containerized deployment
- Kubernetes-ready deployment
- Environment-based configuration
- Audit ownership/export
- Backup/restore documentation
- Firewall/proxy configuration support

On-prem deployment shall not require documents to leave the customer environment.

## 5. SaaS-Ready Architecture

SaaS deployment may be later, but V1 architecture shall support:

- tenantId on all tenant-owned records
- Tenant isolation in API
- Tenant isolation in data access
- Tenant-scoped policies
- Tenant-scoped capabilities
- Tenant-scoped AI provider config
- Tenant-scoped storage partitioning
- Tenant-scoped audit
- Tenant admin boundaries

## 6. Database Requirements

LexaVault shall use relational database persistence for metadata.

Database shall store:

- Tenant configuration
- Packages
- Documents
- Artifacts
- Findings
- Policies
- Workflow timeline
- Review tasks
- AI provider/model/prompt metadata
- AI decision logs
- Feedback records
- Audit query metadata where applicable

Recommended production database: PostgreSQL or compatible relational database.

## 7. Storage Requirements

LexaVault shall use configurable storage provider.

Storage shall support:

- Original artifacts
- Redacted artifacts
- Extracted text/layout artifacts
- Review preview artifacts
- Export artifacts

Storage providers may include:

- Local filesystem for demo
- MinIO/S3-compatible storage for on-prem
- Cloud object storage for SaaS where allowed

V1 may use IDP StorageService abstraction.

## 8. AI/OCR Provider Configuration

LexaVault shall configure AI/OCR providers through environment/application settings and tenant policy.

Configuration shall include:

- Provider type
- Endpoint
- Model name/tag
- Timeout
- Retry count
- Enabled flag
- Tenant scope
- Data retention policy

Ollama-compatible local provider shall be supported as an initial local AI provider.

## 9. Security Configuration

LexaVault shall support:

- Local/demo auth mode
- JWT/OIDC-ready production mode with customer-approved identity providers such as Okta, Microsoft Entra ID/Azure AD, Keycloak, Auth0, Ping Identity, or other OIDC-compatible providers
- API key mode for service-to-service integrations
- Role-based access
- Tenant isolation
- Externalized secrets

No hardcoded secrets shall be committed.

## 10. Configuration Areas

LexaVault shall be configurable for:

- Deployment mode
- Database
- Storage
- Security
- Tenant seed data
- AI provider
- OCR provider
- Redaction provider
- Intake channels
- Review policy
- Retention policy
- Audit mode
- Observability
- UI/API URLs

## 11. Container Requirements

V1 shall provide or support:

- Backend Dockerfile
- Frontend Dockerfile/build
- Docker Compose for local/demo
- Environment variable examples
- Volume/storage mapping
- Local AI provider configuration guidance

## 12. Kubernetes-Ready Requirements

V1 architecture shall not block Kubernetes deployment.

Deployment docs shall consider:

- ConfigMaps
- Secrets
- Persistent volumes
- Database connection
- Object storage
- Health/readiness probes
- Horizontal scaling later
- Worker deployment later

## 13. Observability Requirements

Deployment shall expose:

- Health endpoint
- Readiness endpoint
- Structured logs
- Correlation ID
- Basic metrics
- Provider health where configured

## 14. Backup and Restore

On-prem documentation shall include considerations for:

- Database backup
- Artifact storage backup
- Config backup
- Model/prompt registry backup
- Audit retention
- Restore order

Implementation may be P1, but requirements shall recognize it.

## 14A. Enterprise Operations Requirements

Deployment design shall account for:

- Malware scanner provider configuration where enabled.
- Storage/database encryption configuration.
- Customer-managed key references later.
- Provider health checks for AI, OCR, storage, malware scanner, notification provider, and integrations.
- Degraded-mode behavior for provider outages.
- Retention/purge/legal hold configuration.
- Tenant onboarding/seed configuration.
- Backup/restore for database, artifact storage, tenant config, policy/model/prompt registries, and audit records.

## 15. Acceptance Criteria

1. Local/demo deployment can run the first vertical slice.
2. On-prem deployment does not require cloud AI.
3. tenantId exists on tenant-owned records.
4. Storage provider is configurable.
5. AI provider is configurable.
6. Secrets are externalized.
7. Basic health checks are available.
8. Deployment docs explain local/demo setup.

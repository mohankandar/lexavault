# LexaVault Project Structure

```text
lexavault/
├── backend/                         # Java/Spring Boot service modules
│   ├── pom.xml                       # Maven parent for backend only
│   ├── lexavault-domain/             # Pure Java domain model and domain services
│   ├── lexavault-application/        # Use cases, workflow orchestration, ports
│   ├── lexavault-api/                # REST API, security/web edge, OpenAPI
│   ├── lexavault-infrastructure/     # Persistence, IDP adapters, storage, audit adapters
│   ├── lexavault-ai/                 # AI provider/model/prompt abstractions
│   ├── lexavault-agent/              # Bounded task-agent orchestration
│   ├── lexavault-redaction/          # Redaction engine abstractions/providers
│   ├── lexavault-worker/             # Background jobs/workflow workers
│   └── lexavault-test-support/       # Test fixtures and stubs
│
├── frontend/
│   └── lexavault-ui/                 # UI shell, separate build, split later if needed
│
├── docs/
│   ├── requirements/v1/              # Source-of-truth V1 requirements
│   ├── architecture/                 # Future architecture docs
│   ├── adr/                          # Architecture decision records
│   └── api/                          # API contracts/OpenAPI docs
│
├── .kiro/
│   ├── steering/                     # Small always-on/manual context files
│   └── specs/lexavault-v1/           # Kiro spec outputs: requirements/design/units
│
├── docker/                           # Local/demo container files later
└── scripts/                          # Helper scripts later
```

## Important Boundary Rules

- `lexavault-domain` must be pure Java where practical.
- IDP framework usage belongs in `lexavault-api` and `lexavault-infrastructure`.
- Agents are bounded task agents; they do not make final authorization, policy, vault access, purge, or redaction decisions.
- Workflow, policy, redaction, vault access, and audit remain deterministic and auditable.
- Business term `package` is valid, but implementation should avoid a Java class named `Package`; prefer `DocumentPackage`.

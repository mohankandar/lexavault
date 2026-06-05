# ADR 0001: Use IDP Framework at API and Infrastructure Edges

## Status
Accepted

## Decision
LexaVault will consume the IDP framework for reusable enterprise infrastructure capabilities such as web/error handling, security, data, audit, storage, and observability.

LexaVault domain logic will remain independent from IDP framework implementation details.

## Consequences
- Domain code stays testable and portable.
- Infrastructure adapters can use IDP abstractions.
- LexaVault-specific workflow, policy, redaction, AI, agent, vault, and review logic remain inside LexaVault.

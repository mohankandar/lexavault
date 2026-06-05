# LexaVault V1 Specification Set

This folder contains the LexaVault V1 requirement documents for Kiro.

LexaVault V1 is a tenant-configurable, local-first AI, secure document intelligence, redaction, vault, and compliance workflow platform.

These documents intentionally describe the full V1 product direction so Kiro can place architecture boundaries correctly from the beginning. Implementation must still be sliced into controlled vertical units.

## Documents

1. `01-capability-model.md` - capability-driven platform model.
2. `02-requirements.md` - main V1 product requirements.
3. `03-ui-flow-requirements.md` - UI flow and screens.
4. `04-ai-governance-requirements.md` - local-first AI, model governance, prompt registry, decision logs, feedback/training foundation.
5. `05-event-workflow-requirements.md` - workflow states, domain events, audit events, future outbox readiness.
6. `06-deployment-requirements.md` - local/demo, on-prem, SaaS-ready deployment requirements.
7. `07-vertical-slice-plan.md` - first implementation slice.

## Kiro Instruction

Kiro must not implement all requirements in one pass.

Expected sequence:

1. Review these requirements.
2. Produce Application Design.
3. Produce Unit-of-Work Plan.
4. Wait for review.
5. Implement one vertical slice/unit at a time.
6. Keep the system buildable after each unit.

9. `09-cross-cutting-enterprise-requirements.md`
   - Enterprise cross-cutting requirements: malware scanning, redaction verification, retention, encryption/key management, notifications, access requests, tenant onboarding, output/export, AI resource controls, provider degraded mode, and reporting.

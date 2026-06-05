# LexaVault V1 AI Governance and Model Lifecycle Requirements

## 1. Purpose

AI is a first-class LexaVault V1 capability.

LexaVault shall provide local-first, governed, auditable AI-assisted document intelligence from the beginning.

The AI architecture shall support local/on-prem models first, with cloud/external providers optional and controlled by tenant policy and contract.

## 2. Core AI Positioning

LexaVault V1 shall be positioned as a local-first AI-assisted document intelligence platform where customers can run AI inside their own environment, use customer-approved model endpoints, or enable cloud providers only when allowed by policy and contract.


## Bounded Task Agent Requirements

LexaVault V1 shall include bounded task agents as part of the AI-native architecture.

Agents may:

- classify packages and documents
- extract fields and metadata
- detect sensitive data candidates
- validate findings using context
- explain policy outcomes
- summarize review reasons
- recommend next actions to reviewers

Agents shall not:

- make final policy decisions
- make final redaction decisions
- authorize vault access
- approve unmasking or original access
- purge records
- bypass human review
- override tenant policy
- change workflow state without deterministic application orchestration

V1 bounded agents shall include:

- Intake Agent
- Document Classification Agent
- Extraction Agent
- Sensitive Data Detection Agent
- Context Validation Agent
- Review Assistant Agent
- Policy Explanation Agent

Every agent result shall include:

- agent name
- input artifact/package/document reference
- structured output
- confidence score where applicable
- evidence references where applicable
- provider/model identifier where applicable
- prompt version where applicable
- correlation ID
- whether human review is required

Module boundary:

- `lexavault-ai` owns provider/model/prompt abstractions and AI provider adapters.
- `lexavault-agent` owns bounded task-agent orchestration and agent result models.


## 3. AI Provider Modes

LexaVault shall support these AI provider modes:

- LOCAL_MODEL
- CUSTOMER_PROVIDER
- CLOUD_PROVIDER
- RULE_ASSISTED
- DISABLED_BY_POLICY for specific provider actions

AI as a product capability is part of V1. Provider usage is configurable.

## 4. Local-First AI Requirements

1. LexaVault shall not require documents to leave the customer environment.
2. LexaVault shall support local model execution for demo/on-prem.
3. LexaVault shall support an Ollama-compatible provider as an initial local provider option.
4. LexaVault shall not hardcode Ollama into domain logic.
5. LexaVault shall call Ollama/local providers through provider-neutral interfaces.
6. Cloud AI shall be disabled unless explicitly allowed by tenant policy.

## 5. AI Provider Abstraction

LexaVault shall define provider-neutral interfaces for:

- Document classification
- Sensitive entity validation
- Context validation
- Explanation generation
- Confidence scoring
- Prompt execution
- Provider health check

Provider implementations may include:

- Ollama-compatible local provider
- Customer HTTP model provider
- Cloud provider later
- Mock/local demo provider for development

## 6. AI Tasks in V1

V1 AI-assisted tasks shall include:

1. Document classification.
2. Validation of sensitive findings.
3. Context-aware entity type suggestion.
4. Confidence scoring.
5. Explanation generation for reviewer.
6. Review assistance.
7. Optional extraction of mortgage/loan-related metadata.

AI shall not directly decide final redaction policy.

## 7. Model Registry

LexaVault shall maintain a model registry.

Model registry entry shall include:

- Model ID
- Provider ID
- Tenant ID or global scope
- Model name
- Model version/tag
- Capability
- Status
- Risk level
- Approved by
- Approved timestamp
- Notes

Model statuses:

- DRAFT
- APPROVED
- ACTIVE
- DEPRECATED
- DISABLED

Requirements:

1. Production processing shall use only approved/active model versions.
2. Disabled models shall not be used.
3. Model usage shall be recorded in AI decision logs.
4. Model changes shall be audited.

## 8. Prompt Registry

LexaVault shall maintain a prompt registry for LLM-based tasks.

Prompt registry entry shall include:

- Prompt ID
- Prompt name
- Prompt version
- Task type
- Model compatibility
- Prompt template reference
- Expected output schema
- Status
- Approved by
- Approved timestamp

Requirements:

1. Prompt changes shall be versioned.
2. AI decision logs shall reference prompt version.
3. Disabled prompts shall not be used.
4. Prompt output should be structured where practical.

## 9. AI Decision Log

Every AI-assisted task shall record AI decision metadata.

AI decision log shall include:

- AI decision ID
- Tenant ID
- Package ID
- Document ID
- Finding ID where applicable
- Provider ID
- Model ID
- Prompt ID
- Prompt version
- Input hash
- Output hash
- Confidence
- Explanation/reason
- Provider metadata
- Created timestamp
- Correlation ID

Raw sensitive input/output shall not be stored permanently by default.

Tenant policy may allow or disallow raw input/output retention.

## 10. Tenant AI Policy

Tenant AI policy shall control:

- Allowed AI modes
- Allowed providers
- Whether cloud providers are allowed
- Whether local provider is required
- Whether raw AI input/output retention is allowed
- Confidence thresholds
- Human review thresholds
- Timeout/retry policy
- Whether tenant data may be used for evaluation/training
- Whether dataset export is allowed

## 11. AI Safety Requirements

1. AI failures shall not corrupt workflow state.
2. AI timeout shall fail safely.
3. Low-confidence AI output shall route to review.
4. AI output shall be explainable enough for review/audit.
5. AI shall not be the final authority for policy decisions.
6. AI calls shall be auditable.
7. Raw sensitive values shall not be logged.
8. AI prompt and output handling shall follow tenant policy.

## 11A. AI Resource and Prompt Safety Requirements

LexaVault shall apply resource, runtime, and safety controls to AI provider usage.

Requirements:

1. AI provider calls shall support timeout and retry configuration.
2. AI provider calls shall support maximum input size limits.
3. AI provider calls shall support per-tenant enable/disable behavior.
4. AI provider failures shall route to safe fallback, review, or failed state according to tenant policy.
5. Document contents shall be treated as untrusted input.
6. Prompts shall separate system instructions from document content.
7. AI output shall be validated against expected schema where practical.
8. AI output shall not be allowed to override deterministic policy.
9. External/cloud AI calls shall be blocked unless tenant policy allows.
10. Suspicious or malformed AI output shall route to review or safe failure.

## 12. Human Feedback Capture

LexaVault shall capture reviewer feedback for future model evaluation and improvement.

Feedback shall include:

- Original finding
- Detector source
- AI provider/model/prompt metadata
- Confidence score
- Reviewer action
- Corrected entity type
- Corrected coordinates/location
- Corrected policy/redaction action
- Reviewer reason/comment
- Timestamp
- Tenant ID
- Package/document reference

## 13. Evaluation Dataset Preparation

LexaVault shall prepare reviewed findings for future evaluation datasets.

Requirements:

1. Reviewed feedback shall be stored in governed form.
2. Raw sensitive values shall be protected, masked, tokenized, or excluded based on tenant policy.
3. Dataset export shall require authorization.
4. Tenant data shall not be used for training/evaluation unless explicitly allowed by tenant policy.
5. Dataset preparation is P1; full training pipeline is V2.

## 14. Full Training Pipeline

Full training pipeline is not required for first V1 implementation.

Future training pipeline may include:

- Dataset versioning
- Label review
- Train/evaluation split
- Model training
- Evaluation reports
- Approval workflow
- Model registry update
- Deployment approval
- Rollback
- Drift monitoring

Priority: V2

## 15. Acceptance Criteria

1. LexaVault can call a local AI provider through an abstraction.
2. LexaVault records provider/model/prompt metadata for AI-assisted decisions.
3. LexaVault can run without cloud AI.
4. LexaVault can show AI confidence/explanation in review UI.
5. LexaVault can route low-confidence AI output to review.
6. LexaVault can capture reviewer corrections as feedback.
7. LexaVault does not store raw AI input/output unless tenant policy allows.
8. LexaVault keeps policy decisions deterministic and separate from AI suggestions.

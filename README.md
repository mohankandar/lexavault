# LexaVault

LexaVault is an enterprise AI-native document intelligence, redaction, secure vault, human review, and audit platform.

This repository is structured as a monorepo for the initial product build:

- `backend/` contains the Java/Spring Boot multi-module service.
- `frontend/lexavault-ui/` contains the UI shell and can be split into its own repository later.
- `docs/requirements/v1/` contains the source-of-truth V1 requirement documents.
- `.kiro/steering/` contains small Kiro steering files and a manual requirements index.

## Build Strategy

Backend modules are built with Maven from `backend/`.

```bash
cd backend
mvn clean verify
```

The frontend is intentionally outside the Maven parent for now. It can be built separately with Node/Vite when UI implementation begins.

```bash
cd frontend/lexavault-ui
npm install
npm run dev
```

## IDP Framework Usage

LexaVault consumes the IDP framework at API/infrastructure boundaries only. Domain code must remain independent from Spring, JPA, IDP framework classes, OCR SDKs, LLM SDKs, storage SDKs, and redaction provider SDKs.


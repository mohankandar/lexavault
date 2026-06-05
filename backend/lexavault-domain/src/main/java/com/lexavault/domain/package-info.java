/**
 * LexaVault Domain Module.
 *
 * <p>Pure Java domain model: aggregates, value objects, domain events, and domain services.
 * This module has NO external framework dependencies.
 *
 * <h2>Concurrency Note</h2>
 * <p>The domain layer does NOT manage threads or concurrency primitives.
 * Multi-threading is owned by the application, worker, and infrastructure layers.
 * Document processing must be idempotent where practical.
 * A single document must not be processed by two workers at the same time —
 * this is enforced by infrastructure (DB locking, status checks) and worker (thread pool dispatch),
 * not by the domain layer. Worker thread pools should be bounded to avoid overwhelming
 * OCR, AI, and redaction providers.
 */
package com.lexavault.domain;

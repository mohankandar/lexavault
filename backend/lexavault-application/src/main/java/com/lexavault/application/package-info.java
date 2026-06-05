/**
 * LexaVault Application Module.
 *
 * <p>Application use cases, workflow orchestration, and port interfaces (in/out).
 * Repository interfaces and outbound ports are defined in port/out.
 * No framework dependencies.
 *
 * <h2>Concurrency Note</h2>
 * <p>Worker and application layers own concurrency control.
 * Domain layer does not manage threads.
 * Document processing must be idempotent where practical.
 * A single document must not be processed by two workers at the same time.
 * Infrastructure implements ProcessingLockPort for concurrency safety.
 * Worker thread pools should be bounded.
 */
package com.lexavault.application;

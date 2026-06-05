package com.lexavault.application.shared;

/**
 * Base exception for application-layer violations (authorization, capability, validation).
 */
public class ApplicationException extends RuntimeException {

    public ApplicationException(String message) {
        super(message);
    }

    public ApplicationException(String message, Throwable cause) {
        super(message, cause);
    }
}

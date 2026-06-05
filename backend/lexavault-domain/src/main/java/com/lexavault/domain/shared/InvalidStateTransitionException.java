package com.lexavault.domain.shared;

/**
 * Thrown when an invalid workflow state transition is attempted.
 */
public class InvalidStateTransitionException extends DomainException {

    private final String entityType;
    private final String fromState;
    private final String toState;

    public InvalidStateTransitionException(String entityType, String fromState, String toState) {
        super("Invalid state transition for %s: %s -> %s".formatted(entityType, fromState, toState));
        this.entityType = entityType;
        this.fromState = fromState;
        this.toState = toState;
    }

    public String getEntityType() {
        return entityType;
    }

    public String getFromState() {
        return fromState;
    }

    public String getToState() {
        return toState;
    }
}

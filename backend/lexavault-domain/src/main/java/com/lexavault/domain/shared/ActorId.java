package com.lexavault.domain.shared;

import java.util.Objects;

/**
 * Identifies an actor (user or system process) that performs an action.
 */
public record ActorId(String value) {

    public ActorId {
        Objects.requireNonNull(value, "ActorId value must not be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException("ActorId value must not be blank");
        }
    }

    public static ActorId of(String value) {
        return new ActorId(value);
    }

    public static ActorId system(String processName) {
        return new ActorId("system:" + processName);
    }

    @Override
    public String toString() {
        return value;
    }
}

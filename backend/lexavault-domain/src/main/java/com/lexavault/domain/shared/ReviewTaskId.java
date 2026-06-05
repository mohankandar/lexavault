package com.lexavault.domain.shared;

import java.util.Objects;
import java.util.UUID;

public record ReviewTaskId(UUID value) {

    public ReviewTaskId {
        Objects.requireNonNull(value, "ReviewTaskId value must not be null");
    }

    public static ReviewTaskId generate() {
        return new ReviewTaskId(UUID.randomUUID());
    }

    public static ReviewTaskId of(UUID value) {
        return new ReviewTaskId(value);
    }

    public static ReviewTaskId of(String value) {
        return new ReviewTaskId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

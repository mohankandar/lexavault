package com.lexavault.domain.shared;

import java.util.Objects;
import java.util.UUID;

public record PolicyId(UUID value) {

    public PolicyId {
        Objects.requireNonNull(value, "PolicyId value must not be null");
    }

    public static PolicyId generate() {
        return new PolicyId(UUID.randomUUID());
    }

    public static PolicyId of(UUID value) {
        return new PolicyId(value);
    }

    public static PolicyId of(String value) {
        return new PolicyId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

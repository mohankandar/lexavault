package com.lexavault.domain.shared;

import java.util.Objects;
import java.util.UUID;

public record PolicyVersionId(UUID value) {

    public PolicyVersionId {
        Objects.requireNonNull(value, "PolicyVersionId value must not be null");
    }

    public static PolicyVersionId generate() {
        return new PolicyVersionId(UUID.randomUUID());
    }

    public static PolicyVersionId of(UUID value) {
        return new PolicyVersionId(value);
    }

    public static PolicyVersionId of(String value) {
        return new PolicyVersionId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

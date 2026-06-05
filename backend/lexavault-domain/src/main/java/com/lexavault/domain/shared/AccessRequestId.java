package com.lexavault.domain.shared;

import java.util.Objects;
import java.util.UUID;

public record AccessRequestId(UUID value) {

    public AccessRequestId {
        Objects.requireNonNull(value, "AccessRequestId value must not be null");
    }

    public static AccessRequestId generate() {
        return new AccessRequestId(UUID.randomUUID());
    }

    public static AccessRequestId of(UUID value) {
        return new AccessRequestId(value);
    }

    public static AccessRequestId of(String value) {
        return new AccessRequestId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

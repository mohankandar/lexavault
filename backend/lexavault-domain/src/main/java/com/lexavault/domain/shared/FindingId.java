package com.lexavault.domain.shared;

import java.util.Objects;
import java.util.UUID;

public record FindingId(UUID value) {

    public FindingId {
        Objects.requireNonNull(value, "FindingId value must not be null");
    }

    public static FindingId generate() {
        return new FindingId(UUID.randomUUID());
    }

    public static FindingId of(UUID value) {
        return new FindingId(value);
    }

    public static FindingId of(String value) {
        return new FindingId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

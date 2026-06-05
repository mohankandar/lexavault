package com.lexavault.domain.shared;

import java.util.Objects;
import java.util.UUID;

/**
 * Strongly typed identifier for a document package.
 */
public record PackageId(UUID value) {

    public PackageId {
        Objects.requireNonNull(value, "PackageId value must not be null");
    }

    public static PackageId generate() {
        return new PackageId(UUID.randomUUID());
    }

    public static PackageId of(UUID value) {
        return new PackageId(value);
    }

    public static PackageId of(String value) {
        return new PackageId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

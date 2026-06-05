package com.lexavault.domain.shared;

import java.util.Objects;
import java.util.UUID;

public record ArtifactId(UUID value) {

    public ArtifactId {
        Objects.requireNonNull(value, "ArtifactId value must not be null");
    }

    public static ArtifactId generate() {
        return new ArtifactId(UUID.randomUUID());
    }

    public static ArtifactId of(UUID value) {
        return new ArtifactId(value);
    }

    public static ArtifactId of(String value) {
        return new ArtifactId(UUID.fromString(value));
    }

    @Override
    public String toString() {
        return value.toString();
    }
}

package com.lexavault.domain.shared;

import java.util.Objects;

/**
 * SHA-256 checksum of a file/artifact.
 */
public record Checksum(String algorithm, String value) {

    public Checksum {
        Objects.requireNonNull(algorithm, "Checksum algorithm must not be null");
        Objects.requireNonNull(value, "Checksum value must not be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException("Checksum value must not be blank");
        }
    }

    public static Checksum sha256(String hexValue) {
        return new Checksum("SHA-256", hexValue);
    }

    @Override
    public String toString() {
        return algorithm + ":" + value;
    }
}

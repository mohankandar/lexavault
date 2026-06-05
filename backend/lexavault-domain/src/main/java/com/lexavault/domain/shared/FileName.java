package com.lexavault.domain.shared;

import java.util.Objects;

public record FileName(String value) {

    public FileName {
        Objects.requireNonNull(value, "FileName must not be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException("FileName must not be blank");
        }
    }

    public static FileName of(String value) {
        return new FileName(value);
    }

    public String extension() {
        int dot = value.lastIndexOf('.');
        return dot >= 0 ? value.substring(dot + 1).toLowerCase() : "";
    }

    @Override
    public String toString() {
        return value;
    }
}

package com.lexavault.domain.shared;

import java.util.Objects;

public record MimeType(String value) {

    public static final MimeType APPLICATION_PDF = new MimeType("application/pdf");

    public MimeType {
        Objects.requireNonNull(value, "MimeType must not be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException("MimeType must not be blank");
        }
    }

    public static MimeType of(String value) {
        return new MimeType(value);
    }

    public boolean isPdf() {
        return "application/pdf".equalsIgnoreCase(value);
    }

    @Override
    public String toString() {
        return value;
    }
}

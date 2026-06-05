package com.lexavault.domain.document;

import java.util.Objects;

/**
 * Classification of a document (e.g., LOAN_APPLICATION, CREDIT_AUTHORIZATION, IDENTIFICATION).
 */
public record DocumentType(String code) {

    public DocumentType {
        Objects.requireNonNull(code, "DocumentType code must not be null");
        if (code.isBlank()) {
            throw new IllegalArgumentException("DocumentType code must not be blank");
        }
    }

    public static DocumentType of(String code) {
        return new DocumentType(code);
    }

    @Override
    public String toString() {
        return code;
    }
}

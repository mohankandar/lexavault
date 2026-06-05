package com.lexavault.domain.packageaggregate;

import java.util.Objects;

/**
 * Describes the type/category of a document package (e.g., MORTGAGE_APPLICATION, LOAN_PACKAGE).
 */
public record PackageType(String code) {

    public PackageType {
        Objects.requireNonNull(code, "PackageType code must not be null");
        if (code.isBlank()) {
            throw new IllegalArgumentException("PackageType code must not be blank");
        }
    }

    public static PackageType of(String code) {
        return new PackageType(code);
    }

    @Override
    public String toString() {
        return code;
    }
}

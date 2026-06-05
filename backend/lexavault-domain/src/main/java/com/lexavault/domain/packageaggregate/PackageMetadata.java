package com.lexavault.domain.packageaggregate;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Flexible metadata for a package (source channel, external reference, etc.).
 */
public record PackageMetadata(Map<String, String> values) {

    public PackageMetadata {
        values = values == null ? Map.of() : Collections.unmodifiableMap(new LinkedHashMap<>(values));
    }

    public static PackageMetadata empty() {
        return new PackageMetadata(Map.of());
    }

    public static PackageMetadata of(Map<String, String> values) {
        return new PackageMetadata(values);
    }

    public Optional<String> get(String key) {
        return Optional.ofNullable(values.get(key));
    }

    public Optional<String> externalReference() {
        return get("externalReference");
    }

    public Optional<String> sourceChannel() {
        return get("sourceChannel");
    }
}

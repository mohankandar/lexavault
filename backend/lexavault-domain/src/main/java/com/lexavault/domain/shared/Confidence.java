package com.lexavault.domain.shared;

/**
 * Confidence score between 0.0 (no confidence) and 1.0 (full confidence).
 */
public record Confidence(double value) {

    public Confidence {
        if (value < 0.0 || value > 1.0) {
            throw new IllegalArgumentException(
                    "Confidence must be between 0.0 and 1.0, got: " + value);
        }
    }

    public static Confidence of(double value) {
        return new Confidence(value);
    }

    public static Confidence full() {
        return new Confidence(1.0);
    }

    public static Confidence none() {
        return new Confidence(0.0);
    }

    public boolean isAbove(double threshold) {
        return value > threshold;
    }

    public boolean isAtOrAbove(double threshold) {
        return value >= threshold;
    }

    public boolean isBelow(double threshold) {
        return value < threshold;
    }

    @Override
    public String toString() {
        return String.format("%.4f", value);
    }
}

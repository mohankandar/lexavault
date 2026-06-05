package com.lexavault.domain.shared;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class ConfidenceTest {

    @Test
    void rejectsNegativeValue() {
        assertThatThrownBy(() -> Confidence.of(-0.1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("between 0.0 and 1.0");
    }

    @Test
    void rejectsValueAboveOne() {
        assertThatThrownBy(() -> Confidence.of(1.1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("between 0.0 and 1.0");
    }

    @Test
    void acceptsBoundaryValues() {
        assertThatCode(() -> Confidence.of(0.0)).doesNotThrowAnyException();
        assertThatCode(() -> Confidence.of(1.0)).doesNotThrowAnyException();
    }

    @Test
    void isAbove_comparesCorrectly() {
        var confidence = Confidence.of(0.85);

        assertThat(confidence.isAbove(0.8)).isTrue();
        assertThat(confidence.isAbove(0.85)).isFalse();
        assertThat(confidence.isAbove(0.9)).isFalse();
    }

    @Test
    void isBelow_comparesCorrectly() {
        var confidence = Confidence.of(0.5);

        assertThat(confidence.isBelow(0.7)).isTrue();
        assertThat(confidence.isBelow(0.5)).isFalse();
    }
}

package com.devicemon.events;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class ComparisonOperatorTest {

    @ParameterizedTest(name = "{1} {0} {2} -> {3}")
    @CsvSource({
            "GREATER_THAN, 87.3, 80.0, true",
            "GREATER_THAN, 80.0, 80.0, false",   // boundary: strictly greater
            "GREATER_THAN, 75.0, 80.0, false",
            "LESS_THAN,    9.9,  10.0, true",
            "LESS_THAN,    10.0, 10.0, false",
            "EQUALS,       42.0, 42.0, true",
            "EQUALS,       42.0000000000001, 42.0, true", // floating point noise tolerated
            "EQUALS,       42.01, 42.0, false"
    })
    void evaluatesThreshold(ComparisonOperator op, double value, double threshold, boolean expected) {
        assertThat(op.isViolatedBy(value, threshold)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({"0.1, 0.30000000000000004"})
    void equalsHandlesClassicRoundingError(double a, double sumOfThree) {
        assertThat(ComparisonOperator.EQUALS.isViolatedBy(a + a + a, 0.3)).isTrue();
        assertThat(ComparisonOperator.EQUALS.isViolatedBy(sumOfThree, 0.3)).isTrue();
    }
}

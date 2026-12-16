package com.devicemon.events;

/**
 * Rule comparison operator. Lives in the event-contracts module because both the rule owner
 * (alert-rule-service) and the evaluator (alert-service) must interpret it identically.
 */
public enum ComparisonOperator {
    GREATER_THAN {
        @Override
        public boolean isViolatedBy(double value, double threshold) {
            return value > threshold;
        }
    },
    LESS_THAN {
        @Override
        public boolean isViolatedBy(double value, double threshold) {
            return value < threshold;
        }
    },
    EQUALS {
        @Override
        public boolean isViolatedBy(double value, double threshold) {
            // Floating point readings are never exactly equal; compare with a relative tolerance.
            double scale = Math.max(1.0, Math.max(Math.abs(value), Math.abs(threshold)));
            return Math.abs(value - threshold) <= EPSILON * scale;
        }
    };

    public static final double EPSILON = 1e-9;

    public abstract boolean isViolatedBy(double value, double threshold);
}

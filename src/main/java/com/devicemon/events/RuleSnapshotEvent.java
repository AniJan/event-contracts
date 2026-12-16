package com.devicemon.events;

import java.time.Instant;
import java.util.UUID;

/**
 * Full state of an alert rule. {@code deleted=true} is a tombstone-like marker; the producer
 * additionally emits a null-value record afterwards so compaction can drop the key.
 */
public record RuleSnapshotEvent(
        UUID eventId,
        UUID ruleId,
        long version,
        UUID deviceId,
        String metricName,
        ComparisonOperator operator,
        double threshold,
        Severity severity,
        boolean enabled,
        boolean deleted,
        Instant occurredAt) {

    public boolean isEvaluable() {
        return enabled && !deleted;
    }
}

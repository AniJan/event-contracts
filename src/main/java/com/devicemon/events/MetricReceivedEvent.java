package com.devicemon.events;

import java.time.Instant;
import java.util.UUID;

/**
 * One accepted measurement. {@code metricId} is generated at ingestion and is the
 * idempotency key for every downstream consumer.
 */
public record MetricReceivedEvent(
        UUID metricId,
        UUID deviceId,
        String metricName,
        double value,
        Instant measuredAt,
        Instant receivedAt) {
}

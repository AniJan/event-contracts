package com.devicemon.events;

import java.time.Instant;
import java.util.UUID;

/**
 * Published whenever an alert instance opens or closes. Intended consumers: a notification
 * service (e-mail / Slack / PagerDuty), dashboards, an audit store.
 */
public record AlertEvent(
        UUID eventId,
        Type type,
        UUID alertId,
        UUID deviceId,
        UUID ruleId,
        String metricName,
        double triggerValue,
        Severity severity,
        Instant openedAt,
        Instant closedAt,
        String closeReason) {

    public enum Type {
        OPENED,
        CLOSED
    }
}

package com.devicemon.events;

/**
 * Kafka topic names. Every topic is keyed by the aggregate id that requires ordering:
 * device.events / rule.events by their own id (log-compacted, so a new consumer can rebuild
 * a full projection), metrics.raw by deviceId so all readings of a device land on one
 * partition and are evaluated sequentially.
 */
public final class Topics {
    public static final String DEVICE_EVENTS = "device.events.v1";
    public static final String USER_EVENTS = "user.events.v1";
    public static final String ORGANIZATION_EVENTS = "organization.events.v1";
    public static final String RULE_EVENTS = "rule.events.v1";
    public static final String METRICS_RAW = "metrics.raw.v1";
    public static final String ALERT_EVENTS = "alert.events.v1";

    private Topics() {
    }
}

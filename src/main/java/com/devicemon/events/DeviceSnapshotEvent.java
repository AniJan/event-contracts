package com.devicemon.events;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

/**
 * Event-carried state transfer: every change publishes the full current state of the device.
 * Consumers upsert their projection and ignore events whose {@code version} is not newer
 * than what they already hold, which makes them idempotent and tolerant to re-delivery.
 *
 * <p>v1.1.0 (additive): {@code customerOrgId} (owning customer organization) and
 * {@code technicianIds} carry the access model, so every service can authorize device-scoped
 * requests locally, without calling device-service.
 * Consumers built against 1.0.0 ignore the new fields (FAIL_ON_UNKNOWN_PROPERTIES=false).
 */
public record DeviceSnapshotEvent(
        UUID eventId,
        UUID deviceId,
        long version,
        String name,
        String type,
        DeviceStatus status,
        UUID customerOrgId,
        Set<UUID> technicianIds,
        Instant occurredAt) {

    public DeviceSnapshotEvent {
        technicianIds = technicianIds == null ? Set.of() : Set.copyOf(technicianIds);
    }
}

package com.devicemon.events;

import java.time.Instant;
import java.util.UUID;

/**
 * Minimal public view of a user (no PII beyond the display name): enough for other services to
 * validate references, e.g. device-service checks that a technicianId really is an active TECHNICIAN.
 * {@code customerOrgId} is set only for CUSTOMER users.
 */
public record UserSnapshotEvent(
        UUID eventId,
        UUID userId,
        long version,
        String name,
        UserRole role,
        UUID customerOrgId,
        String activityStatus,
        Instant occurredAt) {
}

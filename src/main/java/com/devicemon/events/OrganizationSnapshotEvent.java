package com.devicemon.events;

import java.time.Instant;
import java.util.UUID;

/** A customer organization (the company that owns devices). Published by user-service. */
public record OrganizationSnapshotEvent(
        UUID eventId,
        UUID organizationId,
        long version,
        String name,
        String status,
        Instant occurredAt) {
}

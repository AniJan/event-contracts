# event-contracts

The published language between DeviceMon services: Kafka topic names and event payloads.

* Released as `com.devicemon:event-contracts:<version>` to GitHub Packages (tag `vX.Y.Z` → CI publishes).
* **Minor versions are additive only.** Consumers ignore unknown fields, so producers and consumers upgrade independently.
* Breaking change → new topic version (`*.v2`), dual-publish during migration.

| Version | Change |
|---|---|
| 1.0.0 | Device/Rule/Metric/Alert events |
| 1.1.0 (not yet released) | `DeviceSnapshotEvent.customerOrgId`, `technicianIds`; `UserSnapshotEvent` (with `customerOrgId`); `OrganizationSnapshotEvent`; `UserRole`; `user.events.v1`, `organization.events.v1` |

```bash
mvn install   # local development
```

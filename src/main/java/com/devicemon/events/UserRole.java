package com.devicemon.events;

/** Business roles of human users. Mirrors Keycloak realm roles of the same name. */
public enum UserRole {
    /** Sees and manages everything. */
    ADMIN,
    /** Member of a customer organization; sees the organization's devices ({@code device.customer_org_id}). */
    CUSTOMER,
    /** Works on devices explicitly assigned to him ({@code device_technician}). */
    TECHNICIAN
}

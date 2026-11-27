package com.smartcity.model;

/**
 * Operating status of a streetlight.
 */
public enum LightStatus {
    ON("Operational - Active", "bg-success"),
    DIMMED("Energy Saving - Dimmed", "bg-info text-dark"),
    OFF("Standby - Off", "bg-secondary"),
    FAULT("Hardware Fault", "bg-danger");

    private final String label;
    private final String badgeClass;

    LightStatus(String label, String badgeClass) {
        this.label = label;
        this.badgeClass = badgeClass;
    }

    public String getLabel() {
        return label;
    }

    public String getBadgeClass() {
        return badgeClass;
    }
}

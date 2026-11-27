package com.smartcity.model;

/**
 * Enumeration of hierarchical tiers in Smart City zoning (Composite Pattern).
 */
public enum ZoneType {
    CITY("City Level"),
    DISTRICT("District Level"),
    STREET("Street Level"),
    BUILDING("Building Facility");

    private final String displayName;

    ZoneType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

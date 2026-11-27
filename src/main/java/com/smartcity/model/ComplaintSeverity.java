package com.smartcity.model;

/**
 * Severity levels defining complaint escalation criteria (Chain of Responsibility).
 */
public enum ComplaintSeverity {
    LOW("Low", "Minor municipal issues (e.g., street trash, minor light flicker)", 1),
    MEDIUM("Medium", "Localized public disturbances, plumbing leaks, parking blockage", 2),
    HIGH("High", "Hazardous electrical faults, district water main burst, gas line warnings", 3),
    CRITICAL("Critical", "Catastrophic infrastructure failure, structural hazard, life safety emergency", 4);

    private final String label;
    private final String description;
    private final int level;

    ComplaintSeverity(String label, String description, int level) {
        this.label = label;
        this.description = description;
        this.level = level;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public int getLevel() {
        return level;
    }
}

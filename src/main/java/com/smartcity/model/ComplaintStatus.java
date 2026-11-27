package com.smartcity.model;

/**
 * Lifecycle status of citizen complaints.
 */
public enum ComplaintStatus {
    SUBMITTED("Submitted", "bg-secondary"),
    ESCALATED("Escalated", "bg-warning text-dark"),
    RESOLVED("Resolved", "bg-success"),
    REJECTED("Rejected", "bg-danger");

    private final String label;
    private final String badgeClass;

    ComplaintStatus(String label, String badgeClass) {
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

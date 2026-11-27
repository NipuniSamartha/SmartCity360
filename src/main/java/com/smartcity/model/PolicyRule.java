package com.smartcity.model;

import java.io.Serializable;

/**
 * Municipal ordinance or operational policy defined in a Domain-Specific Language (DSL).
 * Evaluated by the Interpreter Pattern.
 */
public class PolicyRule implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private String category;
    private String description;
    private String dslExpression;
    private String severity;
    private String penaltyOrAction;
    private boolean active;

    public PolicyRule() {
        this.active = true;
    }

    public PolicyRule(String id, String name, String category, String description, 
                      String dslExpression, String severity, String penaltyOrAction, boolean active) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.dslExpression = dslExpression;
        this.severity = severity;
        this.penaltyOrAction = penaltyOrAction;
        this.active = active;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDslExpression() {
        return dslExpression;
    }

    public void setDslExpression(String dslExpression) {
        this.dslExpression = dslExpression;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getPenaltyOrAction() {
        return penaltyOrAction;
    }

    public void setPenaltyOrAction(String penaltyOrAction) {
        this.penaltyOrAction = penaltyOrAction;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}

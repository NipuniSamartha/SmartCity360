package com.smartcity.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Audit log entry capturing who processed or escalated a complaint, supporting complete traceability.
 */
public class EscalationLogEntry implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private LocalDateTime timestamp;
    private String handlerRole;
    private String handlerName;
    private String actionTaken;
    private String notes;
    private boolean terminalResolution;

    public EscalationLogEntry() {
        this.timestamp = LocalDateTime.now();
    }

    public EscalationLogEntry(String handlerRole, String handlerName, String actionTaken, 
                              String notes, boolean terminalResolution) {
        this.timestamp = LocalDateTime.now();
        this.handlerRole = handlerRole;
        this.handlerName = handlerName;
        this.actionTaken = actionTaken;
        this.notes = notes;
        this.terminalResolution = terminalResolution;
    }

    public String getFormattedTimestamp() {
        return timestamp != null ? timestamp.format(FORMATTER) : "";
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getHandlerRole() {
        return handlerRole;
    }

    public void setHandlerRole(String handlerRole) {
        this.handlerRole = handlerRole;
    }

    public String getHandlerName() {
        return handlerName;
    }

    public void setHandlerName(String handlerName) {
        this.handlerName = handlerName;
    }

    public String getActionTaken() {
        return actionTaken;
    }

    public void setActionTaken(String actionTaken) {
        this.actionTaken = actionTaken;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isTerminalResolution() {
        return terminalResolution;
    }

    public void setTerminalResolution(boolean terminalResolution) {
        this.terminalResolution = terminalResolution;
    }
}

package com.smartcity.pattern.cor;

import com.smartcity.model.Complaint;
import com.smartcity.model.ComplaintStatus;
import com.smartcity.model.EscalationLogEntry;

import java.time.LocalDateTime;

/**
 * Abstract Handler for the Chain of Responsibility Pattern (Part C).
 * Defines the request handling interface and maintains a reference to the successor handler.
 * 
 * DESIGN PATTERN JUSTIFICATION:
 * Chain of Responsibility decouples the sender of a complaint (citizen / portal)
 * from its receiver by giving multiple handlers a chance to inspect, escalate,
 * or resolve the complaint. Handlers can be added, reordered, or configured dynamically
 * without altering the client code.
 */
public abstract class ComplaintHandler {

    protected ComplaintHandler nextHandler;
    protected final String handlerRole;
    protected final String handlerName;

    public ComplaintHandler(String handlerRole, String handlerName) {
        this.handlerRole = handlerRole;
        this.handlerName = handlerName;
    }

    /**
     * Sets the successor handler in the chain.
     * Returns the next handler to allow fluent chain construction.
     */
    public ComplaintHandler setNext(ComplaintHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    /**
     * Template method or abstract entry point to evaluate and process the complaint.
     */
    public abstract void processComplaint(Complaint complaint);

    /**
     * Records an escalation audit log entry and passes the complaint along the chain.
     */
    protected void passToNext(Complaint complaint, String reason) {
        EscalationLogEntry log = new EscalationLogEntry(
            handlerRole,
            handlerName,
            "Escalated to Successor",
            reason,
            false
        );
        complaint.addEscalationLog(log);
        complaint.setStatus(ComplaintStatus.ESCALATED);

        if (nextHandler != null) {
            nextHandler.processComplaint(complaint);
        } else {
            // Reached terminal end of chain without a resolving handler
            EscalationLogEntry terminalLog = new EscalationLogEntry(
                "System Fallback",
                "Automated Dispatch",
                "Unresolved - Terminal Escalation",
                "No successor handler configured to resolve severity: " + complaint.getSeverity(),
                false
            );
            complaint.addEscalationLog(terminalLog);
        }
    }

    /**
     * Resolves the complaint at this handler's authority level.
     */
    protected void resolve(Complaint complaint, String resolutionNotes) {
        complaint.setStatus(ComplaintStatus.RESOLVED);
        complaint.setResolvedBy(handlerRole + " (" + handlerName + ")");
        complaint.setFinalResolutionNotes(resolutionNotes);
        complaint.setDateResolved(LocalDateTime.now());

        EscalationLogEntry log = new EscalationLogEntry(
            handlerRole,
            handlerName,
            "Resolved Issue",
            resolutionNotes,
            true
        );
        complaint.addEscalationLog(log);
    }

    public String getHandlerRole() {
        return handlerRole;
    }

    public String getHandlerName() {
        return handlerName;
    }

    public ComplaintHandler getNextHandler() {
        return nextHandler;
    }
}

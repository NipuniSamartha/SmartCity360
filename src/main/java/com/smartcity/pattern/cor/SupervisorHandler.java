package com.smartcity.pattern.cor;

import com.smartcity.model.Complaint;
import com.smartcity.model.ComplaintSeverity;

/**
 * Concrete Handler 2 in the Chain of Responsibility Pattern (Part C).
 * Represents Municipal Operations Supervisors.
 * Resolves MEDIUM severity complaints (localized pipe leaks, illegal parking blocks, noise violations).
 * Escalates HIGH and CRITICAL complaints upwards.
 */
public class SupervisorHandler extends ComplaintHandler {

    public SupervisorHandler(String handlerName) {
        super("Municipal Supervisor", handlerName);
    }

    public SupervisorHandler() {
        super("Municipal Supervisor", "Supervisor David Vance (District Ops)");
    }

    @Override
    public void processComplaint(Complaint complaint) {
        if (complaint.getSeverity() == ComplaintSeverity.MEDIUM) {
            String note = "Reviewed by Municipal Supervisor. Work order issued to specialized repair crew. " +
                          "Action taken: Crew dispatched with departmental priority clearance.";
            resolve(complaint, note);
        } else {
            String escalationReason = "High impact incident (" + complaint.getSeverity().getLabel() + 
                                      ") requires executive budget clearance or multi-agency coordination. " +
                                      "Escalated to City Manager.";
            passToNext(complaint, escalationReason);
        }
    }
}

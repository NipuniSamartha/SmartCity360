package com.smartcity.pattern.cor;

import com.smartcity.model.Complaint;
import com.smartcity.model.ComplaintSeverity;

/**
 * Concrete Handler 1 in the Chain of Responsibility Pattern (Part C).
 * Represents frontline field staff and neighborhood service desks.
 * Resolves LOW severity complaints (routine maintenance, simple inquiries, litter).
 * Escalates MEDIUM, HIGH, and CRITICAL complaints upwards.
 */
public class LocalStaffHandler extends ComplaintHandler {

    public LocalStaffHandler(String handlerName) {
        super("Local Field Staff", handlerName);
    }

    public LocalStaffHandler() {
        super("Local Field Staff", "Officer Samantha Miller (Ward Desk 4)");
    }

    @Override
    public void processComplaint(Complaint complaint) {
        if (complaint.getSeverity() == ComplaintSeverity.LOW) {
            String note = "Inspected on-site by Local Field Staff. Routine maintenance scheduled or completed. " +
                          "Action taken: Direct standard remediation dispatched.";
            resolve(complaint, note);
        } else {
            String escalationReason = "Incident severity (" + complaint.getSeverity().getLabel() + 
                                      ") exceeds Local Field Staff delegation threshold. " +
                                      "Forwarded to Municipal Operations Supervisor for departmental intervention.";
            passToNext(complaint, escalationReason);
        }
    }
}

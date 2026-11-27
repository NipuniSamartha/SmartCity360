package com.smartcity.pattern.cor;

import com.smartcity.model.Complaint;
import com.smartcity.model.ComplaintSeverity;

/**
 * Concrete Handler 4 in the Chain of Responsibility Pattern (Part C).
 * Represents the Disaster Management & Emergency Response Directorate.
 * Resolves CRITICAL complaints (natural disasters, chemical hazard, grid blackout, structural collapse).
 */
public class EmergencyDirectorHandler extends ComplaintHandler {

    public EmergencyDirectorHandler(String handlerName) {
        super("Emergency Response Director", handlerName);
    }

    public EmergencyDirectorHandler() {
        super("Emergency Response Director", "Director Marcus Chen (Civil Defense & Crisis HQ)");
    }

    @Override
    public void processComplaint(Complaint complaint) {
        if (complaint.getSeverity() == ComplaintSeverity.CRITICAL) {
            String note = "CRISIS PROTOCOL INITIATED: Civil defense units, emergency first responders, and municipal engineers deployed. " +
                          "Action taken: Hazard containment zone established, residents alerted via broadcast siren, emergency triage active.";
            resolve(complaint, note);
        } else {
            // Fallback if lower severity somehow reached here
            String note = "Processed under expedited emergency directorate oversight. Action taken: Direct resolution order enacted.";
            resolve(complaint, note);
        }
    }
}

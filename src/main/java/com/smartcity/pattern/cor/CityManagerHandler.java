package com.smartcity.pattern.cor;

import com.smartcity.model.Complaint;
import com.smartcity.model.ComplaintSeverity;

/**
 * Concrete Handler 3 in the Chain of Responsibility Pattern (Part C).
 * Represents the City Executive Manager / Municipal Commissioner.
 * Resolves HIGH severity complaints (district power outage, water main burst, traffic gridlock).
 * Escalates CRITICAL catastrophic incidents to the Emergency Directorate.
 */
public class CityManagerHandler extends ComplaintHandler {

    public CityManagerHandler(String handlerName) {
        super("City Executive Manager", handlerName);
    }

    public CityManagerHandler() {
        super("City Executive Manager", "Commissioner Elena Rostova (Office of City Mgmt)");
    }

    @Override
    public void processComplaint(Complaint complaint) {
        if (complaint.getSeverity() == ComplaintSeverity.HIGH) {
            String note = "Authorized by City Manager. Emergency contractor mobilized and budget allocation approved. " +
                          "Action taken: Rapid response intervention executed across municipal utility channels.";
            resolve(complaint, note);
        } else {
            String escalationReason = "Incident classified as CRITICAL emergency. " +
                                      "Risk to public safety or structural collapse requires full Disaster Management Directorate mobilization.";
            passToNext(complaint, escalationReason);
        }
    }
}

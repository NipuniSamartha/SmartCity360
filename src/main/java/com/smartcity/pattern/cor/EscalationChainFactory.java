package com.smartcity.pattern.cor;

/**
 * Factory for creating and wiring the Chain of Responsibility handlers (Part C).
 */
public class EscalationChainFactory {

    /**
     * Builds and links the default municipal escalation chain:
     * Local Field Staff -> Municipal Supervisor -> City Executive Manager -> Emergency Response Director
     * 
     * @return Head of the handler chain (LocalStaffHandler)
     */
    public static ComplaintHandler createStandardChain() {
        ComplaintHandler localStaff = new LocalStaffHandler();
        ComplaintHandler supervisor = new SupervisorHandler();
        ComplaintHandler cityManager = new CityManagerHandler();
        ComplaintHandler emergencyDirector = new EmergencyDirectorHandler();

        // Wire chain links
        localStaff.setNext(supervisor)
                  .setNext(cityManager)
                  .setNext(emergencyDirector);

        return localStaff;
    }

    /**
     * Builds a custom configured chain allowing test scenarios or departmental overrides.
     */
    public static ComplaintHandler createCustomChain(ComplaintHandler... handlers) {
        if (handlers == null || handlers.length == 0) {
            throw new IllegalArgumentException("At least one handler must be provided for custom escalation chain.");
        }
        for (int i = 0; i < handlers.length - 1; i++) {
            handlers[i].setNext(handlers[i + 1]);
        }
        return handlers[0];
    }
}

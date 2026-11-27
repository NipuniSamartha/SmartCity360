package com.smartcity.context;

import com.smartcity.repository.ComplaintRepository;
import com.smartcity.repository.EnergyRepository;
import com.smartcity.repository.PolicyRepository;
import com.smartcity.repository.StreetlightRepository;
import com.smartcity.repository.ZoneRepository;
import com.smartcity.service.ComplaintEscalationService;
import com.smartcity.service.DashboardService;
import com.smartcity.service.EnergySecurityService;
import com.smartcity.service.PolicyInterpreterService;
import com.smartcity.service.StreetlightFleetService;
import com.smartcity.service.ZoneHierarchyService;

/**
 * Application Context Container managing in-memory singleton repositories and services.
 * Ensures zero external database configuration is needed while preserving clean modularity.
 */
public class AppContext {

    private static final AppContext INSTANCE = new AppContext();

    // Repositories
    private final EnergyRepository energyRepository;
    private final ZoneRepository zoneRepository;
    private final ComplaintRepository complaintRepository;
    private final StreetlightRepository streetlightRepository;
    private final PolicyRepository policyRepository;

    // Services
    private final EnergySecurityService energySecurityService;
    private final ZoneHierarchyService zoneHierarchyService;
    private final ComplaintEscalationService complaintEscalationService;
    private final StreetlightFleetService streetlightFleetService;
    private final PolicyInterpreterService policyInterpreterService;
    private final DashboardService dashboardService;

    private AppContext() {
        // Initialize repositories
        this.energyRepository = new EnergyRepository();
        this.zoneRepository = new ZoneRepository();
        this.complaintRepository = new ComplaintRepository();
        this.streetlightRepository = new StreetlightRepository();
        this.policyRepository = new PolicyRepository();

        // Initialize services with dependency injection
        this.energySecurityService = new EnergySecurityService(energyRepository);
        this.zoneHierarchyService = new ZoneHierarchyService(zoneRepository);
        this.complaintEscalationService = new ComplaintEscalationService(complaintRepository);
        this.streetlightFleetService = new StreetlightFleetService(streetlightRepository);
        this.policyInterpreterService = new PolicyInterpreterService(policyRepository);
        this.dashboardService = new DashboardService(
            energySecurityService,
            zoneHierarchyService,
            complaintEscalationService,
            streetlightFleetService,
            policyInterpreterService
        );
    }

    public static AppContext getInstance() {
        return INSTANCE;
    }

    public EnergyRepository getEnergyRepository() {
        return energyRepository;
    }

    public ZoneRepository getZoneRepository() {
        return zoneRepository;
    }

    public ComplaintRepository getComplaintRepository() {
        return complaintRepository;
    }

    public StreetlightRepository getStreetlightRepository() {
        return streetlightRepository;
    }

    public PolicyRepository getPolicyRepository() {
        return policyRepository;
    }

    public EnergySecurityService getEnergySecurityService() {
        return energySecurityService;
    }

    public ZoneHierarchyService getZoneHierarchyService() {
        return zoneHierarchyService;
    }

    public ComplaintEscalationService getComplaintEscalationService() {
        return complaintEscalationService;
    }

    public StreetlightFleetService getStreetlightFleetService() {
        return streetlightFleetService;
    }

    public PolicyInterpreterService getPolicyInterpreterService() {
        return policyInterpreterService;
    }

    public DashboardService getDashboardService() {
        return dashboardService;
    }

    /**
     * Resets all repositories back to pristine realistic sample seed data.
     */
    public synchronized void resetAllData() {
        energyRepository.seedSampleData();
        zoneRepository.seedSampleData();
        complaintRepository.seedSampleData();
        streetlightRepository.seedSampleData();
        policyRepository.seedSampleData();
    }
}

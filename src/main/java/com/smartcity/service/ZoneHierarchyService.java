package com.smartcity.service;

import com.smartcity.model.ZoneMetrics;
import com.smartcity.pattern.composite.BuildingZone;
import com.smartcity.pattern.composite.ZoneComponent;
import com.smartcity.repository.ZoneRepository;

/**
 * Service orchestrating hierarchical municipal zone operations (Part B - Composite Pattern).
 */
public class ZoneHierarchyService {

    private final ZoneRepository zoneRepository;

    public ZoneHierarchyService(ZoneRepository zoneRepository) {
        this.zoneRepository = zoneRepository;
    }

    public ZoneComponent getRootCity() {
        return zoneRepository.getRootCity();
    }

    public ZoneComponent findZoneById(String id) {
        return zoneRepository.findById(id);
    }

    /**
     * Executes the uniform "shutdownPower" command at any selected zone tier.
     */
    public boolean executePowerShutdown(String zoneId) {
        ZoneComponent target = findZoneById(zoneId);
        if (target != null) {
            target.shutdownPower();
            return true;
        }
        return false;
    }

    /**
     * Executes the uniform "restorePower" command at any selected zone tier.
     */
    public boolean executePowerRestoration(String zoneId) {
        ZoneComponent target = findZoneById(zoneId);
        if (target != null) {
            target.restorePower();
            return true;
        }
        return false;
    }

    /**
     * Retrieves aggregated metrics across any selected node in the composite tree.
     */
    public ZoneMetrics getZoneMetrics(String zoneId) {
        ZoneComponent target = findZoneById(zoneId);
        if (target != null) {
            return target.getAggregatedMetrics();
        }
        return rootCityMetrics();
    }

    public ZoneMetrics rootCityMetrics() {
        return zoneRepository.getRootCity().getAggregatedMetrics();
    }

    /**
     * Adds a new building facility dynamically into a street composite.
     */
    public boolean addBuilding(String parentStreetId, String buildingId, String name, 
                               String buildingUse, double normalKw, double standbyKw, 
                               int sensors, double backupKw) {
        BuildingZone newBuilding = new BuildingZone(
            buildingId, name, buildingUse, normalKw, standbyKw, sensors, backupKw
        );
        return zoneRepository.addBuilding(parentStreetId, newBuilding);
    }

    public void resetZones() {
        zoneRepository.seedSampleData();
    }

    public ZoneRepository getZoneRepository() {
        return zoneRepository;
    }
}

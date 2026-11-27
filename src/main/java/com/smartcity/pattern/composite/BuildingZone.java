package com.smartcity.pattern.composite;

import com.smartcity.model.ZoneMetrics;
import com.smartcity.model.ZoneType;

import java.util.Collections;
import java.util.List;

/**
 * Leaf Component in the Composite Pattern (Part B).
 * Represents an individual facility or building structure (e.g., Hospital, School, Apartment Complex).
 * Leaves cannot hold children; invoking add/remove throws UnsupportedOperationException.
 */
public class BuildingZone implements ZoneComponent {
    private static final long serialVersionUID = 1L;

    private final String id;
    private final String name;
    private final ZoneType type = ZoneType.BUILDING;
    private final String buildingUse; // e.g. "Commercial", "Residential", "Hospital", "Industrial"
    private boolean powerActive;
    private double normalPowerKw;
    private double standbyPowerKw;
    private int activeSensors;
    private double backupGeneratorCapacityKw;

    public BuildingZone(String id, String name, String buildingUse, double normalPowerKw, 
                        double standbyPowerKw, int activeSensors, double backupGeneratorCapacityKw) {
        this.id = id;
        this.name = name;
        this.buildingUse = buildingUse;
        this.normalPowerKw = normalPowerKw;
        this.standbyPowerKw = standbyPowerKw;
        this.activeSensors = activeSensors;
        this.backupGeneratorCapacityKw = backupGeneratorCapacityKw;
        this.powerActive = true;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public ZoneType getType() {
        return type;
    }

    public String getBuildingUse() {
        return buildingUse;
    }

    @Override
    public void shutdownPower() {
        this.powerActive = false;
    }

    @Override
    public void restorePower() {
        this.powerActive = true;
    }

    @Override
    public boolean isPowerActive() {
        return powerActive;
    }

    @Override
    public double reportEnergyUsageKw() {
        // When active, draws normal operating load; when shut down, draws minimal standby/emergency load
        return powerActive ? normalPowerKw : standbyPowerKw;
    }

    @Override
    public ZoneMetrics getAggregatedMetrics() {
        return new ZoneMetrics(
            1,
            powerActive ? 1 : 0,
            powerActive ? 0 : 1,
            reportEnergyUsageKw(),
            reportEnergyUsageKw() * 24.0,
            activeSensors,
            backupGeneratorCapacityKw
        );
    }

    @Override
    public void add(ZoneComponent component) {
        throw new UnsupportedOperationException("Cannot add child components to a leaf BuildingZone (" + name + ").");
    }

    @Override
    public void remove(ZoneComponent component) {
        throw new UnsupportedOperationException("Cannot remove child components from a leaf BuildingZone (" + name + ").");
    }

    @Override
    public List<ZoneComponent> getChildren() {
        return Collections.emptyList();
    }

    @Override
    public ZoneComponent findById(String targetId) {
        if (this.id.equalsIgnoreCase(targetId)) {
            return this;
        }
        return null;
    }

    public double getNormalPowerKw() {
        return normalPowerKw;
    }

    public void setNormalPowerKw(double normalPowerKw) {
        this.normalPowerKw = normalPowerKw;
    }

    public double getStandbyPowerKw() {
        return standbyPowerKw;
    }

    public void setStandbyPowerKw(double standbyPowerKw) {
        this.standbyPowerKw = standbyPowerKw;
    }

    public int getActiveSensors() {
        return activeSensors;
    }

    public void setActiveSensors(int activeSensors) {
        this.activeSensors = activeSensors;
    }

    public double getBackupGeneratorCapacityKw() {
        return backupGeneratorCapacityKw;
    }

    public void setBackupGeneratorCapacityKw(double backupGeneratorCapacityKw) {
        this.backupGeneratorCapacityKw = backupGeneratorCapacityKw;
    }
}

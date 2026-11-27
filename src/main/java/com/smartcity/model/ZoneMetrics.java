package com.smartcity.model;

import java.io.Serializable;

/**
 * Metric summary calculated recursively across zone components.
 */
public class ZoneMetrics implements Serializable {
    private static final long serialVersionUID = 1L;

    private int totalBuildings;
    private int onlineBuildings;
    private int offlineBuildings;
    private double totalPowerConsumptionKw;
    private double dailyEnergyKWh;
    private int activeSensors;
    private double backupGeneratorCapacityKw;

    public ZoneMetrics() {}

    public ZoneMetrics(int totalBuildings, int onlineBuildings, int offlineBuildings, 
                       double totalPowerConsumptionKw, double dailyEnergyKWh, 
                       int activeSensors, double backupGeneratorCapacityKw) {
        this.totalBuildings = totalBuildings;
        this.onlineBuildings = onlineBuildings;
        this.offlineBuildings = offlineBuildings;
        this.totalPowerConsumptionKw = totalPowerConsumptionKw;
        this.dailyEnergyKWh = dailyEnergyKWh;
        this.activeSensors = activeSensors;
        this.backupGeneratorCapacityKw = backupGeneratorCapacityKw;
    }

    public int getTotalBuildings() {
        return totalBuildings;
    }

    public void setTotalBuildings(int totalBuildings) {
        this.totalBuildings = totalBuildings;
    }

    public int getOnlineBuildings() {
        return onlineBuildings;
    }

    public void setOnlineBuildings(int onlineBuildings) {
        this.onlineBuildings = onlineBuildings;
    }

    public int getOfflineBuildings() {
        return offlineBuildings;
    }

    public void setOfflineBuildings(int offlineBuildings) {
        this.offlineBuildings = offlineBuildings;
    }

    public double getTotalPowerConsumptionKw() {
        return totalPowerConsumptionKw;
    }

    public void setTotalPowerConsumptionKw(double totalPowerConsumptionKw) {
        this.totalPowerConsumptionKw = totalPowerConsumptionKw;
    }

    public double getDailyEnergyKWh() {
        return dailyEnergyKWh;
    }

    public void setDailyEnergyKWh(double dailyEnergyKWh) {
        this.dailyEnergyKWh = dailyEnergyKWh;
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

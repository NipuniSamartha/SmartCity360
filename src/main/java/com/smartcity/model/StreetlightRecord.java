package com.smartcity.model;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * View model / Data record representing an individual deployed streetlight in the city.
 */
public class StreetlightRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String modelCode;
    private String district;
    private String streetName;
    private double latitude;
    private double longitude;
    private LightStatus status;
    private int brightnessPercent;
    private double totalBurningHours;
    private double powerConsumptionKWh;
    private LocalDate lastMaintenanceDate;

    public StreetlightRecord() {}

    public StreetlightRecord(String id, String modelCode, String district, String streetName, 
                             double latitude, double longitude, LightStatus status, 
                             int brightnessPercent, double totalBurningHours, 
                             double powerConsumptionKWh, LocalDate lastMaintenanceDate) {
        this.id = id;
        this.modelCode = modelCode;
        this.district = district;
        this.streetName = streetName;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = status;
        this.brightnessPercent = brightnessPercent;
        this.totalBurningHours = totalBurningHours;
        this.powerConsumptionKWh = powerConsumptionKWh;
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getModelCode() {
        return modelCode;
    }

    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getStreetName() {
        return streetName;
    }

    public void setStreetName(String streetName) {
        this.streetName = streetName;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public LightStatus getStatus() {
        return status;
    }

    public void setStatus(LightStatus status) {
        this.status = status;
    }

    public int getBrightnessPercent() {
        return brightnessPercent;
    }

    public void setBrightnessPercent(int brightnessPercent) {
        this.brightnessPercent = brightnessPercent;
    }

    public double getTotalBurningHours() {
        return totalBurningHours;
    }

    public void setTotalBurningHours(double totalBurningHours) {
        this.totalBurningHours = totalBurningHours;
    }

    public double getPowerConsumptionKWh() {
        return powerConsumptionKWh;
    }

    public void setPowerConsumptionKWh(double powerConsumptionKWh) {
        this.powerConsumptionKWh = powerConsumptionKWh;
    }

    public LocalDate getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }

    public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }
}

package com.smartcity.pattern.flyweight;

import com.smartcity.model.LightStatus;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Extrinsic State container in the Flyweight Pattern (Part D).
 * Represents unique per-unit attributes: location coordinates, individual telemetry,
 * real-time dimming, and runtime operating hours.
 * 
 * References the shared intrinsic StreetlightType flyweight.
 */
public class StreetlightContext implements Serializable {
    private static final long serialVersionUID = 1L;

    // EXTRINSIC STATE (Unique to each specific physical installation)
    private final String id;
    private final String district;
    private final String streetName;
    private final double latitude;
    private final double longitude;
    private final StreetlightType type; // Reference to shared Flyweight

    private LightStatus status;
    private int brightnessPercent;
    private double totalBurningHours;
    private double totalEnergyKWh;
    private LocalDate lastMaintenanceDate;

    public StreetlightContext(String id, String district, String streetName, 
                              double latitude, double longitude, StreetlightType type, 
                              LightStatus status, int brightnessPercent, 
                              double totalBurningHours, double totalEnergyKWh, 
                              LocalDate lastMaintenanceDate) {
        this.id = id;
        this.district = district;
        this.streetName = streetName;
        this.latitude = latitude;
        this.longitude = longitude;
        this.type = type;
        this.status = status != null ? status : LightStatus.ON;
        this.brightnessPercent = brightnessPercent;
        this.totalBurningHours = totalBurningHours;
        this.totalEnergyKWh = totalEnergyKWh;
        this.lastMaintenanceDate = lastMaintenanceDate != null ? lastMaintenanceDate : LocalDate.now();
    }

    /**
     * Delegates lighting adjustment to the shared flyweight, passing 'this' as the extrinsic context.
     */
    public double applyCommand(int targetBrightness, LightStatus targetStatus) {
        return type.operate(this, targetBrightness, targetStatus);
    }

    /**
     * Calculates current power draw using shared flyweight specs.
     */
    public double getCurrentPowerKw() {
        if (status == LightStatus.OFF || status == LightStatus.FAULT) {
            return 0.0;
        }
        return (type.getWattage() * (brightnessPercent / 100.0)) / 1000.0;
    }

    public String getId() {
        return id;
    }

    public String getDistrict() {
        return district;
    }

    public String getStreetName() {
        return streetName;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public StreetlightType getType() {
        return type;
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

    public double getTotalEnergyKWh() {
        return totalEnergyKWh;
    }

    public void setTotalEnergyKWh(double totalEnergyKWh) {
        this.totalEnergyKWh = totalEnergyKWh;
    }

    public LocalDate getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }

    public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }
}

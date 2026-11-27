package com.smartcity.pattern.flyweight;

import com.smartcity.model.LightStatus;

import java.io.Serializable;

/**
 * Flyweight Interface / Intrinsic State representation for Streetlights (Part D).
 * 
 * DESIGN PATTERN JUSTIFICATION:
 * In a metropolitan deployment of tens of thousands of smart streetlights,
 * the luminaire hardware specifications (model, wattage, manufacturer, optical curve,
 * firmware revision, max lumens) are identical across large batches.
 * 
 * The Flyweight Pattern factors out this INTRINSIC state into shared, immutable flyweight objects,
 * passing unique EXTRINSIC state (coordinates, live status, street ID, dimming level)
 * into operations from outside. This drastically cuts heap allocation and prevents GC thrashing.
 */
public class StreetlightType implements Serializable {
    private static final long serialVersionUID = 1L;

    // INTRINSIC STATE (Shared, invariant, stored internally within the flyweight)
    private final String modelCode;
    private final String modelName;
    private final int wattage;
    private final String luminaireType;
    private final String manufacturer;
    private final int colorTempKelvin;
    private final int maxLumens;
    private final String firmwareVersion;
    private final double hardwareCostUsd;

    public StreetlightType(String modelCode, String modelName, int wattage, String luminaireType, 
                           String manufacturer, int colorTempKelvin, int maxLumens, 
                           String firmwareVersion, double hardwareCostUsd) {
        this.modelCode = modelCode;
        this.modelName = modelName;
        this.wattage = wattage;
        this.luminaireType = luminaireType;
        this.manufacturer = manufacturer;
        this.colorTempKelvin = colorTempKelvin;
        this.maxLumens = maxLumens;
        this.firmwareVersion = firmwareVersion;
        this.hardwareCostUsd = hardwareCostUsd;
    }

    /**
     * Operation that receives EXTRINSIC state from the caller context.
     * Computes real-time power draw and operational diagnostics using shared intrinsic specs.
     * 
     * @param context Extrinsic state container (light ID, coordinates, status)
     * @param targetBrightness Desired brightness percentage (0 - 100)
     * @param targetStatus Desired light status
     * @return Current active power consumption in Kilowatts
     */
    public double operate(StreetlightContext context, int targetBrightness, LightStatus targetStatus) {
        context.setStatus(targetStatus);
        context.setBrightnessPercent(Math.max(0, Math.min(100, targetBrightness)));

        if (targetStatus == LightStatus.OFF || targetStatus == LightStatus.FAULT) {
            return 0.0;
        }

        // Calculate power draw based on intrinsic wattage and extrinsic brightness
        double effectiveWatts = this.wattage * (context.getBrightnessPercent() / 100.0);
        return effectiveWatts / 1000.0; // Return in Kilowatts
    }

    public String getModelCode() {
        return modelCode;
    }

    public String getModelName() {
        return modelName;
    }

    public int getWattage() {
        return wattage;
    }

    public String getLuminaireType() {
        return luminaireType;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getColorTempKelvin() {
        return colorTempKelvin;
    }

    public int getMaxLumens() {
        return maxLumens;
    }

    public String getFirmwareVersion() {
        return firmwareVersion;
    }

    public double getHardwareCostUsd() {
        return hardwareCostUsd;
    }

    @Override
    public String toString() {
        return "StreetlightType[" + modelCode + " - " + modelName + " (" + wattage + "W " + luminaireType + ")]";
    }
}

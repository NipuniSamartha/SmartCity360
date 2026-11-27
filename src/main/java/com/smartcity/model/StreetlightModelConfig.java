package com.smartcity.model;

import java.io.Serializable;

/**
 * Configuration specification for a streetlight luminaire model.
 * In the Flyweight Pattern, these specifications are shared across thousands of instances.
 */
public class StreetlightModelConfig implements Serializable {
    private static final long serialVersionUID = 1L;

    private String modelCode;
    private String modelName;
    private int wattage;
    private String luminaireType;
    private String manufacturer;
    private int colorTempKelvin;
    private int maxLumens;
    private String firmwareVersion;
    private double hardwareCostUsd;

    public StreetlightModelConfig() {}

    public StreetlightModelConfig(String modelCode, String modelName, int wattage, String luminaireType, 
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

    public String getModelCode() {
        return modelCode;
    }

    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public int getWattage() {
        return wattage;
    }

    public void setWattage(int wattage) {
        this.wattage = wattage;
    }

    public String getLuminaireType() {
        return luminaireType;
    }

    public void setLuminaireType(String luminaireType) {
        this.luminaireType = luminaireType;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public int getColorTempKelvin() {
        return colorTempKelvin;
    }

    public void setColorTempKelvin(int colorTempKelvin) {
        this.colorTempKelvin = colorTempKelvin;
    }

    public int getMaxLumens() {
        return maxLumens;
    }

    public void setMaxLumens(int maxLumens) {
        this.maxLumens = maxLumens;
    }

    public String getFirmwareVersion() {
        return firmwareVersion;
    }

    public void setFirmwareVersion(String firmwareVersion) {
        this.firmwareVersion = firmwareVersion;
    }

    public double getHardwareCostUsd() {
        return hardwareCostUsd;
    }

    public void setHardwareCostUsd(double hardwareCostUsd) {
        this.hardwareCostUsd = hardwareCostUsd;
    }
}

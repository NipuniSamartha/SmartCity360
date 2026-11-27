package com.smartcity.model;

import java.io.Serializable;
import java.time.Instant;

/**
 * Represents raw energy meter measurement payload captured from edge IoT sensors.
 * This object is transmitted through composable security layers (Decorator Pattern).
 */
public class EnergyPayload implements Serializable {
    private static final long serialVersionUID = 1L;

    private String meterId;
    private String substationId;
    private Instant timestamp;
    private double activePowerKw;
    private double voltageV;
    private double currentA;
    private double gridFrequencyHz;
    private double totalKWh;

    public EnergyPayload() {
        this.timestamp = Instant.now();
    }

    public EnergyPayload(String meterId, String substationId, double activePowerKw, 
                         double voltageV, double currentA, double gridFrequencyHz, double totalKWh) {
        this.meterId = meterId;
        this.substationId = substationId;
        this.timestamp = Instant.now();
        this.activePowerKw = activePowerKw;
        this.voltageV = voltageV;
        this.currentA = currentA;
        this.gridFrequencyHz = gridFrequencyHz;
        this.totalKWh = totalKWh;
    }

    public String toJsonString() {
        return String.format(
            "{\"meterId\":\"%s\",\"substationId\":\"%s\",\"timestamp\":\"%s\"," +
            "\"activePowerKw\":%.2f,\"voltageV\":%.1f,\"currentA\":%.2f," +
            "\"gridFrequencyHz\":%.2f,\"totalKWh\":%.2f}",
            meterId, substationId, timestamp.toString(), activePowerKw, voltageV, currentA, gridFrequencyHz, totalKWh
        );
    }

    public String getMeterId() {
        return meterId;
    }

    public void setMeterId(String meterId) {
        this.meterId = meterId;
    }

    public String getSubstationId() {
        return substationId;
    }

    public void setSubstationId(String substationId) {
        this.substationId = substationId;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public double getActivePowerKw() {
        return activePowerKw;
    }

    public void setActivePowerKw(double activePowerKw) {
        this.activePowerKw = activePowerKw;
    }

    public double getVoltageV() {
        return voltageV;
    }

    public void setVoltageV(double voltageV) {
        this.voltageV = voltageV;
    }

    public double getCurrentA() {
        return currentA;
    }

    public void setCurrentA(double currentA) {
        this.currentA = currentA;
    }

    public double getGridFrequencyHz() {
        return gridFrequencyHz;
    }

    public void setGridFrequencyHz(double gridFrequencyHz) {
        this.gridFrequencyHz = gridFrequencyHz;
    }

    public double getTotalKWh() {
        return totalKWh;
    }

    public void setTotalKWh(double totalKWh) {
        this.totalKWh = totalKWh;
    }
}

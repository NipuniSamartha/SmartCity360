package com.smartcity.pattern.decorator;

import java.util.ArrayList;
import java.util.List;

/**
 * Concrete Component in the Decorator Pattern (Part A).
 * Represents the fundamental, unadorned data stream originating directly
 * from an edge IoT energy meter or substation telemetry probe.
 */
public class EnergyMeterDataStream implements DataStream {

    private final String meterId;

    public EnergyMeterDataStream(String meterId) {
        if (meterId == null || meterId.trim().isEmpty()) {
            this.meterId = "MTR-DEFAULT-001";
        } else {
            this.meterId = meterId.trim();
        }
    }

    @Override
    public String writeData(String rawData) {
        // Base implementation does not alter or secure the data;
        // it simply acts as the core stream origin.
        return rawData != null ? rawData : "";
    }

    @Override
    public String readData(String securedData) {
        // Base implementation reads raw incoming stream as-is
        return securedData != null ? securedData : "";
    }

    @Override
    public List<String> getSecurityLayers() {
        List<String> layers = new ArrayList<>();
        layers.add("Base Stream [EnergyMeterDataStream: " + meterId + "]");
        return layers;
    }

    @Override
    public String getStreamId() {
        return meterId;
    }
}

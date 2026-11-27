package com.smartcity.repository;

import com.smartcity.model.EnergyPayload;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory thread-safe repository for Energy Meter Telemetry (Part A).
 */
public class EnergyRepository {

    private final Map<String, EnergyPayload> meterStore = new ConcurrentHashMap<>();

    public EnergyRepository() {
        seedSampleData();
    }

    public void seedSampleData() {
        meterStore.clear();
        saveReading(new EnergyPayload("MTR-DOWNTOWN-101", "SUB-CENTRAL-01", 425.80, 400.2, 615.3, 50.02, 184520.5));
        saveReading(new EnergyPayload("MTR-INNOVATION-204", "SUB-TECH-02", 780.50, 399.8, 1125.7, 49.98, 342980.1));
        saveReading(new EnergyPayload("MTR-RESIDENTIAL-308", "SUB-VALLEY-03", 145.20, 230.5, 630.0, 50.01, 89120.4));
        saveReading(new EnergyPayload("MTR-HARBOR-412", "SUB-HARBOR-04", 950.00, 415.0, 1320.4, 49.95, 521400.9));
    }

    public void saveReading(EnergyPayload payload) {
        if (payload != null && payload.getMeterId() != null) {
            meterStore.put(payload.getMeterId(), payload);
        }
    }

    public EnergyPayload findById(String meterId) {
        if (meterId == null) return null;
        return meterStore.get(meterId.trim());
    }

    public List<EnergyPayload> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(meterStore.values()));
    }
}

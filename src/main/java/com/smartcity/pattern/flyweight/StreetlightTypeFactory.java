package com.smartcity.pattern.flyweight;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Flyweight Factory (Part D).
 * Creates and manages the pool of shared StreetlightType flyweights.
 * Ensures that identical intrinsic configurations are never duplicated in heap memory.
 */
public class StreetlightTypeFactory {

    private static final Map<String, StreetlightType> FLYWEIGHT_POOL = new ConcurrentHashMap<>();

    static {
        // Pre-populate standard municipal streetlight models into the flyweight pool
        registerStandardType(new StreetlightType(
            "PHILIPS-LUM-90W-LED",
            "Philips RoadStar Luminaire",
            90,
            "LED Optical Array",
            "Signify / Philips Lighting",
            4000,
            11500,
            "v4.2.1-IoT-Zigbee",
            340.00
        ));

        registerStandardType(new StreetlightType(
            "CREE-HWY-150W-OPTIC",
            "Cree High-Mast Expressway Light",
            150,
            "High-Intensity LED Optic",
            "Cree Lighting Inc.",
            5000,
            21000,
            "v3.8.0-6LoWPAN",
            580.00
        ));

        registerStandardType(new StreetlightType(
            "OSRAM-SOLAR-60W-SMART",
            "Osram EcoSolar Smart Pole",
            60,
            "Solar Photovoltaic LED",
            "Osram AG",
            3000,
            7500,
            "v5.1.2-Matter",
            420.00
        ));

        registerStandardType(new StreetlightType(
            "GE-HISTORIC-75W-AMBER",
            "GE Heritage Decorative Lantern",
            75,
            "Warm Amber Historic Luminaire",
            "GE Current",
            2700,
            8200,
            "v2.4.9-Cellular-IoT",
            490.00
        ));
    }

    private static void registerStandardType(StreetlightType type) {
        FLYWEIGHT_POOL.put(type.getModelCode().toUpperCase(), type);
    }

    /**
     * Retrieves an existing flyweight from the pool or creates and registers a new one if absent.
     */
    public static StreetlightType getStreetlightType(String modelCode, String modelName, int wattage, 
                                                    String luminaireType, String manufacturer, 
                                                    int colorTempKelvin, int maxLumens, 
                                                    String firmwareVersion, double hardwareCostUsd) {
        String key = modelCode.toUpperCase().trim();
        return FLYWEIGHT_POOL.computeIfAbsent(key, k -> new StreetlightType(
            modelCode, modelName, wattage, luminaireType, manufacturer, 
            colorTempKelvin, maxLumens, firmwareVersion, hardwareCostUsd
        ));
    }

    /**
     * Looks up an existing flyweight by model code.
     */
    public static StreetlightType getExistingType(String modelCode) {
        if (modelCode == null) return null;
        return FLYWEIGHT_POOL.get(modelCode.toUpperCase().trim());
    }

    /**
     * Returns the total count of distinct flyweight instances currently stored in memory.
     */
    public static int getPoolSize() {
        return FLYWEIGHT_POOL.size();
    }

    /**
     * Returns all registered shared types.
     */
    public static Collection<StreetlightType> getAllTypes() {
        return Collections.unmodifiableCollection(FLYWEIGHT_POOL.values());
    }
}

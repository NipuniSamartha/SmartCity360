package com.smartcity.repository;

import com.smartcity.model.LightStatus;
import com.smartcity.pattern.flyweight.StreetlightContext;
import com.smartcity.pattern.flyweight.StreetlightType;
import com.smartcity.pattern.flyweight.StreetlightTypeFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * In-memory thread-safe repository managing Smart Streetlights (Part D).
 * Demonstrates the Flyweight Pattern: all streetlight records reference shared intrinsic models.
 */
public class StreetlightRepository {

    private final Map<String, StreetlightContext> lightStore = new ConcurrentHashMap<>();

    public StreetlightRepository() {
        seedSampleData();
    }

    public synchronized void seedSampleData() {
        lightStore.clear();

        StreetlightType philips90w = StreetlightTypeFactory.getExistingType("PHILIPS-LUM-90W-LED");
        StreetlightType cree150w = StreetlightTypeFactory.getExistingType("CREE-HWY-150W-OPTIC");
        StreetlightType osram60w = StreetlightTypeFactory.getExistingType("OSRAM-SOLAR-60W-SMART");
        StreetlightType ge75w = StreetlightTypeFactory.getExistingType("GE-HISTORIC-75W-AMBER");

        // Seed realistic streetlights across the 4 districts
        // 1. Downtown Core
        for (int i = 1; i <= 30; i++) {
            String id = String.format("STL-DT-%04d", i);
            String street = (i <= 15) ? "Grand Avenue" : "Market Street";
            LightStatus status = (i == 12) ? LightStatus.FAULT : (i % 5 == 0 ? LightStatus.DIMMED : LightStatus.ON);
            int brightness = (status == LightStatus.DIMMED) ? 50 : (status == LightStatus.FAULT ? 0 : 90);

            StreetlightContext light = new StreetlightContext(
                id, "Downtown Financial", street,
                37.7749 + (i * 0.0004), -122.4194 + (i * 0.0003),
                philips90w, status, brightness, 2400.0 + (i * 12.5), 180.5 + (i * 2.1),
                LocalDate.now().minusDays(i * 3L)
            );
            lightStore.put(id, light);
        }

        // 2. Innovation & Tech Corridor
        for (int i = 1; i <= 25; i++) {
            String id = String.format("STL-TC-%04d", i);
            String street = (i <= 12) ? "Alan Turing Boulevard" : "Silicon Way";
            LightStatus status = (i % 6 == 0 ? LightStatus.DIMMED : LightStatus.ON);
            int brightness = (status == LightStatus.DIMMED) ? 40 : 100;

            StreetlightContext light = new StreetlightContext(
                id, "Innovation Tech Park", street,
                37.7810 + (i * 0.0005), -122.4080 + (i * 0.0004),
                cree150w, status, brightness, 3100.0 + (i * 15.0), 320.0 + (i * 3.5),
                LocalDate.now().minusDays(i * 2L)
            );
            lightStore.put(id, light);
        }

        // 3. Green Valley Residential
        for (int i = 1; i <= 25; i++) {
            String id = String.format("STL-GV-%04d", i);
            String street = "Maple Terrace Avenue";
            LightStatus status = (i % 4 == 0 ? LightStatus.DIMMED : LightStatus.ON);
            int brightness = (status == LightStatus.DIMMED) ? 60 : 80;

            StreetlightContext light = new StreetlightContext(
                id, "Green Valley Eco-Residential", street,
                37.7650 + (i * 0.0003), -122.4350 + (i * 0.0005),
                osram60w, status, brightness, 1850.0 + (i * 10.0), 95.0 + (i * 1.2),
                LocalDate.now().minusDays(i * 4L)
            );
            lightStore.put(id, light);
        }

        // 4. Harbor Maritime Logistics
        for (int i = 1; i <= 20; i++) {
            String id = String.format("STL-HB-%04d", i);
            String street = "Dockside Maritime Highway";
            LightStatus status = (i == 7) ? LightStatus.FAULT : LightStatus.ON;
            int brightness = (status == LightStatus.FAULT) ? 0 : 100;

            StreetlightContext light = new StreetlightContext(
                id, "Harbor & Maritime Logistics", street,
                37.7920 + (i * 0.0004), -122.3950 + (i * 0.0006),
                ge75w, status, brightness, 4100.0 + (i * 20.0), 240.0 + (i * 2.8),
                LocalDate.now().minusDays(i * 5L)
            );
            lightStore.put(id, light);
        }
    }

    public List<StreetlightContext> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(lightStore.values()));
    }

    public List<StreetlightContext> findByDistrict(String district) {
        if (district == null || district.equalsIgnoreCase("ALL")) {
            return findAll();
        }
        return lightStore.values().stream()
                .filter(l -> l.getDistrict().equalsIgnoreCase(district.trim()))
                .collect(Collectors.toList());
    }

    public StreetlightContext findById(String id) {
        if (id == null) return null;
        return lightStore.get(id.trim());
    }

    public void save(StreetlightContext context) {
        if (context != null && context.getId() != null) {
            lightStore.put(context.getId(), context);
        }
    }

    public int count() {
        return lightStore.size();
    }

    public double calculateTotalKwDraw() {
        return lightStore.values().stream()
                .mapToDouble(StreetlightContext::getCurrentPowerKw)
                .sum();
    }

    public void updateDistrictStatus(String district, LightStatus newStatus, int brightness) {
        List<StreetlightContext> targetLights = findByDistrict(district);
        for (StreetlightContext light : targetLights) {
            light.applyCommand(brightness, newStatus);
        }
    }
}

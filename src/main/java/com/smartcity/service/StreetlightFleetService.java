package com.smartcity.service;

import com.smartcity.model.LightStatus;
import com.smartcity.pattern.flyweight.StreetlightContext;
import com.smartcity.pattern.flyweight.StreetlightFlyweightBenchmark;
import com.smartcity.pattern.flyweight.StreetlightType;
import com.smartcity.pattern.flyweight.StreetlightTypeFactory;
import com.smartcity.repository.StreetlightRepository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

/**
 * Service managing smart streetlight operations and Flyweight memory optimization (Part D).
 */
public class StreetlightFleetService {

    private final StreetlightRepository streetlightRepository;

    public StreetlightFleetService(StreetlightRepository streetlightRepository) {
        this.streetlightRepository = streetlightRepository;
    }

    public List<StreetlightContext> getFleet(String districtFilter) {
        return streetlightRepository.findByDistrict(districtFilter);
    }

    public StreetlightContext getStreetlightById(String id) {
        return streetlightRepository.findById(id);
    }

    /**
     * Operates a single streetlight, invoking the flyweight method with extrinsic state.
     */
    public boolean updateSingleLight(String id, int targetBrightness, LightStatus targetStatus) {
        StreetlightContext light = streetlightRepository.findById(id);
        if (light != null) {
            light.applyCommand(targetBrightness, targetStatus);
            streetlightRepository.save(light);
            return true;
        }
        return false;
    }

    /**
     * Updates an entire district's lighting parameters concurrently.
     */
    public void updateDistrict(String district, int targetBrightness, LightStatus targetStatus) {
        streetlightRepository.updateDistrictStatus(district, targetStatus, targetBrightness);
    }

    /**
     * Adds a new deployed physical streetlight that references an existing shared flyweight.
     */
    public boolean deployNewStreetlight(String id, String district, String streetName, 
                                        double latitude, double longitude, String modelCode) {
        StreetlightType type = StreetlightTypeFactory.getExistingType(modelCode);
        if (type == null) {
            return false;
        }

        StreetlightContext newLight = new StreetlightContext(
            id, district, streetName, latitude, longitude, type,
            LightStatus.ON, 90, 0.0, 0.0, LocalDate.now()
        );
        streetlightRepository.save(newLight);
        return true;
    }

    /**
     * Runs the memory benchmark suite analyzing Flyweight savings vs Naive object allocation.
     */
    public StreetlightFlyweightBenchmark.BenchmarkResult runBenchmark(int simulatedCount) {
        return StreetlightFlyweightBenchmark.runBenchmark(simulatedCount);
    }

    public List<StreetlightFlyweightBenchmark.BenchmarkResult> runComparativeSuite() {
        return StreetlightFlyweightBenchmark.runComparativeSuite();
    }

    public Collection<StreetlightType> getRegisteredModels() {
        return StreetlightTypeFactory.getAllTypes();
    }

    public int getFlyweightPoolSize() {
        return StreetlightTypeFactory.getPoolSize();
    }

    public int getTotalStreetlightsCount() {
        return streetlightRepository.count();
    }

    public double getTotalCurrentKwDraw() {
        return streetlightRepository.calculateTotalKwDraw();
    }

    public void resetFleet() {
        streetlightRepository.seedSampleData();
    }

    public StreetlightRepository getStreetlightRepository() {
        return streetlightRepository;
    }
}

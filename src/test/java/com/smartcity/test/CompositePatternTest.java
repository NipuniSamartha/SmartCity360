package com.smartcity.test;

import com.smartcity.model.ZoneMetrics;
import com.smartcity.model.ZoneType;
import com.smartcity.pattern.composite.BuildingZone;
import com.smartcity.pattern.composite.CityZone;
import com.smartcity.pattern.composite.DistrictZone;
import com.smartcity.pattern.composite.StreetZone;
import com.smartcity.pattern.composite.ZoneComponent;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test suite for Part B - Composite Pattern.
 * Verifies uniform treatment of leaves and composites and recursive command delegation.
 */
public class CompositePatternTest {

    private CityZone testCity;
    private DistrictZone testDistrict;
    private StreetZone testStreet;
    private BuildingZone testBuilding1;
    private BuildingZone testBuilding2;

    @BeforeEach
    public void setUp() {
        testCity = new CityZone("CITY-01", "Test Metropolis");
        testDistrict = new DistrictZone("DIST-01", "North District");
        testStreet = new StreetZone("STR-01", "Main Street");

        testBuilding1 = new BuildingZone("BLD-01", "Hospital", "Healthcare", 500.0, 50.0, 100, 200.0);
        testBuilding2 = new BuildingZone("BLD-02", "School", "Education", 200.0, 20.0, 50, 100.0);

        testStreet.add(testBuilding1);
        testStreet.add(testBuilding2);
        testDistrict.add(testStreet);
        testCity.add(testDistrict);
    }

    @Test
    @DisplayName("Test uniform reportEnergyUsageKw calculates sum recursively")
    public void testUniformEnergyCalculation() {
        // Individual building loads
        assertEquals(500.0, testBuilding1.reportEnergyUsageKw());
        assertEquals(200.0, testBuilding2.reportEnergyUsageKw());

        // Street aggregated load
        assertEquals(700.0, testStreet.reportEnergyUsageKw());

        // District aggregated load
        assertEquals(700.0, testDistrict.reportEnergyUsageKw());

        // Whole city aggregated load
        assertEquals(700.0, testCity.reportEnergyUsageKw());
    }

    @Test
    @DisplayName("Test uniform shutdownPower cascades recursively across the entire tree")
    public void testUniformPowerShutdown() {
        assertTrue(testCity.isPowerActive());
        assertTrue(testBuilding1.isPowerActive());
        assertTrue(testBuilding2.isPowerActive());

        // Invoke shutdown on District
        testDistrict.shutdownPower();

        assertFalse(testDistrict.isPowerActive());
        assertFalse(testStreet.isPowerActive());
        assertFalse(testBuilding1.isPowerActive());
        assertFalse(testBuilding2.isPowerActive());

        // When shut down, draws standby load (50 + 20 = 70 kW)
        assertEquals(70.0, testDistrict.reportEnergyUsageKw());

        // Restore power uniformly
        testDistrict.restorePower();
        assertTrue(testBuilding1.isPowerActive());
        assertTrue(testBuilding2.isPowerActive());
        assertEquals(700.0, testDistrict.reportEnergyUsageKw());
    }

    @Test
    @DisplayName("Test aggregated metrics recursive calculations")
    public void testAggregatedMetrics() {
        ZoneMetrics metrics = testCity.getAggregatedMetrics();
        assertEquals(2, metrics.getTotalBuildings());
        assertEquals(2, metrics.getOnlineBuildings());
        assertEquals(0, metrics.getOfflineBuildings());
        assertEquals(700.0, metrics.getTotalPowerConsumptionKw());
        assertEquals(150, metrics.getActiveSensors());
        assertEquals(300.0, metrics.getBackupGeneratorCapacityKw());
    }

    @Test
    @DisplayName("Test findById recursively locates node in composite tree")
    public void testFindById() {
        ZoneComponent found = testCity.findById("BLD-02");
        assertNotNull(found);
        assertEquals("School", found.getName());
        assertEquals(ZoneType.BUILDING, found.getType());
    }

    @Test
    @DisplayName("Test Leaf BuildingZone throws UnsupportedOperationException on add/remove")
    public void testLeafUnsupportedOperations() {
        BuildingZone extraBuilding = new BuildingZone("BLD-99", "Annex", "Civic", 100.0, 10.0, 10, 50.0);
        assertThrows(UnsupportedOperationException.class, () -> testBuilding1.add(extraBuilding));
        assertThrows(UnsupportedOperationException.class, () -> testBuilding1.remove(extraBuilding));
    }
}

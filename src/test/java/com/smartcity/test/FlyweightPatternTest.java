package com.smartcity.test;

import com.smartcity.model.LightStatus;
import com.smartcity.pattern.flyweight.StreetlightContext;
import com.smartcity.pattern.flyweight.StreetlightFlyweightBenchmark;
import com.smartcity.pattern.flyweight.StreetlightType;
import com.smartcity.pattern.flyweight.StreetlightTypeFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test suite for Part D - Flyweight Pattern.
 * Verifies intrinsic state sharing, extrinsic state separation, and memory benchmarks.
 */
public class FlyweightPatternTest {

    @Test
    @DisplayName("Test Flyweight Factory reuses existing intrinsic StreetlightType instances")
    public void testFlyweightInstanceSharing() {
        StreetlightType type1 = StreetlightTypeFactory.getStreetlightType(
            "TEST-LED-100W", "Test LED", 100, "LED", "TestMfg", 4000, 10000, "v1.0", 250.0
        );

        StreetlightType type2 = StreetlightTypeFactory.getStreetlightType(
            "TEST-LED-100W", "Test LED", 100, "LED", "TestMfg", 4000, 10000, "v1.0", 250.0
        );

        // Crucial test for Flyweight: EXACT SAME object reference in heap!
        assertSame(type1, type2, "Flyweight factory must return identical object reference from pool");
    }

    @Test
    @DisplayName("Test Extrinsic StreetlightContext operates via shared Flyweight")
    public void testExtrinsicContextOperation() {
        StreetlightType sharedType = StreetlightTypeFactory.getExistingType("PHILIPS-LUM-90W-LED");
        assertNotNull(sharedType);

        StreetlightContext light1 = new StreetlightContext(
            "STL-001", "Downtown", "Grand Ave", 37.77, -122.41,
            sharedType, LightStatus.ON, 100, 100.0, 50.0, LocalDate.now()
        );

        StreetlightContext light2 = new StreetlightContext(
            "STL-002", "Downtown", "Market St", 37.78, -122.42,
            sharedType, LightStatus.ON, 50, 200.0, 75.0, LocalDate.now()
        );

        // Both lights share the exact same intrinsic type
        assertSame(light1.getType(), light2.getType());

        // But maintain independent extrinsic power draw:
        // Light 1 at 100% of 90W = 0.090 kW
        assertEquals(0.090, light1.getCurrentPowerKw(), 0.001);

        // Light 2 dimmed to 50% of 90W = 0.045 kW
        assertEquals(0.045, light2.getCurrentPowerKw(), 0.001);

        // Operates via flyweight
        light1.applyCommand(0, LightStatus.OFF);
        assertEquals(LightStatus.OFF, light1.getStatus());
        assertEquals(0.0, light1.getCurrentPowerKw());
    }

    @Test
    @DisplayName("Test Flyweight Memory Benchmark validates dramatic heap reduction")
    public void testMemoryBenchmarkCalculations() {
        StreetlightFlyweightBenchmark.BenchmarkResult result = StreetlightFlyweightBenchmark.runBenchmark(10000);
        assertEquals(10000, result.getObjectCount());
        assertTrue(result.getNaiveTotalMb() > result.getFlyweightTotalMb());
        assertTrue(result.getSavingsPercentage() > 80.0, "Expected > 80% memory reduction with Flyweight");
    }
}

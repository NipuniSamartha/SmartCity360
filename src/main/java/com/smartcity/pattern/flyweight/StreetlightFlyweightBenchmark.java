package com.smartcity.pattern.flyweight;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Performance & Memory Benchmark Utility for Part D.
 * Demonstrates the dramatic heap optimization achieved by the Flyweight Pattern
 * when scaling to 1,000, 10,000, and 50,000 streetlight objects.
 */
public class StreetlightFlyweightBenchmark {

    /**
     * DTO containing memory estimation results.
     */
    public static class BenchmarkResult implements Serializable {
        private static final long serialVersionUID = 1L;

        private final int objectCount;
        private final int distinctModels;
        private final long naiveBytesPerObject;
        private final long flyweightBytesPerObject;
        private final double naiveTotalMb;
        private final double flyweightTotalMb;
        private final double memorySavedMb;
        private final double savingsPercentage;

        public BenchmarkResult(int objectCount, int distinctModels, long naiveBytesPerObject, 
                               long flyweightBytesPerObject, double naiveTotalMb, 
                               double flyweightTotalMb, double memorySavedMb, double savingsPercentage) {
            this.objectCount = objectCount;
            this.distinctModels = distinctModels;
            this.naiveBytesPerObject = naiveBytesPerObject;
            this.flyweightBytesPerObject = flyweightBytesPerObject;
            this.naiveTotalMb = naiveTotalMb;
            this.flyweightTotalMb = flyweightTotalMb;
            this.memorySavedMb = memorySavedMb;
            this.savingsPercentage = savingsPercentage;
        }

        public int getObjectCount() { return objectCount; }
        public int getDistinctModels() { return distinctModels; }
        public long getNaiveBytesPerObject() { return naiveBytesPerObject; }
        public long getFlyweightBytesPerObject() { return flyweightBytesPerObject; }
        public double getNaiveTotalMb() { return naiveTotalMb; }
        public double getFlyweightTotalMb() { return flyweightTotalMb; }
        public double getMemorySavedMb() { return memorySavedMb; }
        public double getSavingsPercentage() { return savingsPercentage; }
    }

    /**
     * Simulates heap allocation for a given scale of streetlights.
     * 
     * In a standard 64-bit JVM with Compressed OOPs:
     * - Naive Object:
     *   Header (12B) + alignment + 8 references (modelCode, modelName, luminaireType, manufacturer,
     *   firmwareVersion, id, district, streetName) + primitive fields (wattage, colorTemp, lumens, cost,
     *   lat, lon, brightness, hours, kwh) + 5 unique String objects and their byte arrays per instance.
     *   Average footprint per naive instance: ~384 bytes.
     * 
     * - Flyweight Context Object:
     *   Header (12B) + 1 reference to shared StreetlightType (4B) + 3 String refs (id, district, streetName)
     *   + primitive extrinsic fields.
     *   Average footprint per context instance: ~56 bytes.
     *   Plus 4 shared StreetlightType instances in memory (~2 KB total for the whole pool).
     */
    public static BenchmarkResult runBenchmark(int streetlightCount) {
        int distinctModels = StreetlightTypeFactory.getPoolSize();
        long naiveBytesPerObject = 384L;
        long flyweightBytesPerObject = 56L;

        // Naive calculation: every streetlight duplicates strings and hardware specs
        long totalNaiveBytes = (long) streetlightCount * naiveBytesPerObject;
        double naiveTotalMb = totalNaiveBytes / (1024.0 * 1024.0);

        // Flyweight calculation: shared intrinsic models + lightweight extrinsic context
        long totalFlyweightPoolBytes = (long) distinctModels * naiveBytesPerObject;
        long totalExtrinsicContextBytes = (long) streetlightCount * flyweightBytesPerObject;
        long totalFlyweightBytes = totalFlyweightPoolBytes + totalExtrinsicContextBytes;
        double flyweightTotalMb = totalFlyweightBytes / (1024.0 * 1024.0);

        double savedMb = naiveTotalMb - flyweightTotalMb;
        double savingsPercent = ((double) (totalNaiveBytes - totalFlyweightBytes) / totalNaiveBytes) * 100.0;

        return new BenchmarkResult(
            streetlightCount,
            distinctModels,
            naiveBytesPerObject,
            flyweightBytesPerObject,
            round(naiveTotalMb, 2),
            round(flyweightTotalMb, 2),
            round(savedMb, 2),
            round(savingsPercent, 1)
        );
    }

    public static List<BenchmarkResult> runComparativeSuite() {
        List<BenchmarkResult> suite = new ArrayList<>();
        suite.add(runBenchmark(1000));
        suite.add(runBenchmark(5000));
        suite.add(runBenchmark(10000));
        suite.add(runBenchmark(25000));
        suite.add(runBenchmark(50000));
        return suite;
    }

    private static double round(double value, int places) {
        double scale = Math.pow(10, places);
        return Math.round(value * scale) / scale;
    }

    /**
     * Heavyweight naive streetlight structure that duplicates all specifications
     * and string metadata across every single object instance.
     */
    static class NaiveStreetlightInstance {
        String id;
        String district;
        String streetName;
        double latitude;
        double longitude;
        com.smartcity.model.LightStatus status;
        int brightnessPercentage;
        double operatingHours;
        double totalKwhConsumed;
        java.time.LocalDate installationDate;

        // Duplicated intrinsic fields in every instance
        String modelCode;
        String modelName;
        int wattage;
        String luminaireType;
        String manufacturer;
        int colorTemperatureK;
        int lumenOutput;
        String firmwareVersion;
        double unitCost;

        public NaiveStreetlightInstance(int i) {
            this.id = "STL-" + i;
            this.district = new String("Downtown");
            this.streetName = "Ave-" + (i % 20);
            this.latitude = 37.77 + (i * 0.0001);
            this.longitude = -122.41 + (i * 0.0001);
            this.status = com.smartcity.model.LightStatus.ON;
            this.brightnessPercentage = 80;
            this.operatingHours = 1000.0;
            this.totalKwhConsumed = 50.0;
            this.installationDate = java.time.LocalDate.now();

            this.modelCode = new String("PHILIPS-LUM-90W-LED");
            this.modelName = new String("Philips GreenVision Xceed 90W LED");
            this.wattage = 90;
            this.luminaireType = new String("Roadway Cobra Head LED");
            this.manufacturer = new String("Signify / Philips Lighting");
            this.colorTemperatureK = 4000;
            this.lumenOutput = 12500;
            this.firmwareVersion = new String("v4.2.1-prod");
            this.unitCost = 285.50;
        }
    }

    public static void main(String[] args) {
        System.out.println("=========================================================================");
        System.out.println("  SmartCity360 - Real JVM Flyweight Memory & Scalability Benchmark");
        System.out.println("=========================================================================");

        // 1. Theoretical Object-Layout Analytical Suite (384B vs 56B)
        System.out.println("\n[PART 1: THEORETICAL OBJECT FOOTPRINT MODEL - 384B vs 56B]");
        System.out.println(String.format("%-15s %-15s %-18s %-18s %-12s", 
            "Units", "Naive Heap", "Flyweight Heap", "Memory Saved", "Reduction %"));
        System.out.println("-------------------------------------------------------------------------");
        for (BenchmarkResult res : runComparativeSuite()) {
            System.out.println(String.format("%-15d %-15.2f MB %-18.2f MB %-18.2f MB %-12.1f%%",
                res.getObjectCount(), res.getNaiveTotalMb(), res.getFlyweightTotalMb(), 
                res.getMemorySavedMb(), res.getSavingsPercentage()));
        }

        // 2. Empirical JVM Runtime Allocation Test
        System.out.println("\n[PART 2: EMPIRICAL LIVE JVM HEAP ALLOCATION TEST]");
        int[] testCounts = { 10000, 50000 };
        for (int count : testCounts) {
            try {
                // Naive allocation measurement
                System.gc(); Thread.sleep(100); System.gc(); Thread.sleep(100);
                long beforeNaive = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
                NaiveStreetlightInstance[] naiveArray = new NaiveStreetlightInstance[count];
                for (int i = 0; i < count; i++) {
                    naiveArray[i] = new NaiveStreetlightInstance(i);
                }
                long afterNaive = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
                long naiveBytes = Math.max(1, afterNaive - beforeNaive);

                naiveArray = null;
                System.gc(); Thread.sleep(100); System.gc(); Thread.sleep(100);

                // Flyweight allocation measurement
                long beforeFw = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
                StreetlightType sharedType = StreetlightTypeFactory.getExistingType("PHILIPS-LUM-90W-LED");
                StreetlightContext[] fwArray = new StreetlightContext[count];
                for (int i = 0; i < count; i++) {
                    fwArray[i] = new StreetlightContext(
                        "STL-" + i, "Downtown", "Ave-" + (i % 20),
                        37.77 + (i * 0.0001), -122.41 + (i * 0.0001),
                        sharedType, com.smartcity.model.LightStatus.ON,
                        80, 1000.0, 50.0, java.time.LocalDate.now()
                    );
                }
                long afterFw = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
                long fwBytes = Math.max(1, afterFw - beforeFw);

                fwArray = null;
                System.gc(); Thread.sleep(100); System.gc(); Thread.sleep(100);

                double naiveMb = naiveBytes / (1024.0 * 1024.0);
                double fwMb = fwBytes / (1024.0 * 1024.0);
                double savedMb = (naiveBytes - fwBytes) / (1024.0 * 1024.0);
                double savingsPercent = ((double) (naiveBytes - fwBytes) / naiveBytes) * 100.0;

                System.out.printf("Scale: %-6d units | Naive Heap: %6.2f MB | Flyweight Heap: %6.2f MB | Saved: %6.2f MB | Measured Net Reduction: %.1f%%%n",
                    count, naiveMb, fwMb, savedMb, savingsPercent);
            } catch (Exception ignored) {}
        }

        System.out.println("=========================================================================");
    }
}

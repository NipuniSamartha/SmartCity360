package com.smartcity.service;

import com.smartcity.model.Complaint;
import com.smartcity.model.ComplaintStatus;
import com.smartcity.model.ZoneMetrics;
import com.smartcity.pattern.flyweight.StreetlightFlyweightBenchmark;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service aggregating real-time metrics across all five smart city modules for the executive dashboard.
 */
public class DashboardService {

    private final EnergySecurityService energySecurityService;
    private final ZoneHierarchyService zoneHierarchyService;
    private final ComplaintEscalationService complaintEscalationService;
    private final StreetlightFleetService streetlightFleetService;
    private final PolicyInterpreterService policyInterpreterService;

    public DashboardService(EnergySecurityService energySecurityService, 
                            ZoneHierarchyService zoneHierarchyService, 
                            ComplaintEscalationService complaintEscalationService, 
                            StreetlightFleetService streetlightFleetService, 
                            PolicyInterpreterService policyInterpreterService) {
        this.energySecurityService = energySecurityService;
        this.zoneHierarchyService = zoneHierarchyService;
        this.complaintEscalationService = complaintEscalationService;
        this.streetlightFleetService = streetlightFleetService;
        this.policyInterpreterService = policyInterpreterService;
    }

    public static class DashboardSummary implements Serializable {
        private static final long serialVersionUID = 1L;

        private ZoneMetrics cityMetrics;
        private int totalComplaints;
        private int resolvedComplaints;
        private int escalatedComplaints;
        private int totalStreetlights;
        private double streetlightKwDraw;
        private int activePoliciesCount;
        private StreetlightFlyweightBenchmark.BenchmarkResult streetlightBenchmark;

        public ZoneMetrics getCityMetrics() { return cityMetrics; }
        public void setCityMetrics(ZoneMetrics cityMetrics) { this.cityMetrics = cityMetrics; }

        public int getTotalComplaints() { return totalComplaints; }
        public void setTotalComplaints(int totalComplaints) { this.totalComplaints = totalComplaints; }

        public int getResolvedComplaints() { return resolvedComplaints; }
        public void setResolvedComplaints(int resolvedComplaints) { this.resolvedComplaints = resolvedComplaints; }

        public int getEscalatedComplaints() { return escalatedComplaints; }
        public void setEscalatedComplaints(int escalatedComplaints) { this.escalatedComplaints = escalatedComplaints; }

        public int getTotalStreetlights() { return totalStreetlights; }
        public void setTotalStreetlights(int totalStreetlights) { this.totalStreetlights = totalStreetlights; }

        public double getStreetlightKwDraw() { return streetlightKwDraw; }
        public void setStreetlightKwDraw(double streetlightKwDraw) { this.streetlightKwDraw = streetlightKwDraw; }

        public int getActivePoliciesCount() { return activePoliciesCount; }
        public void setActivePoliciesCount(int activePoliciesCount) { this.activePoliciesCount = activePoliciesCount; }

        public StreetlightFlyweightBenchmark.BenchmarkResult getStreetlightBenchmark() { return streetlightBenchmark; }
        public void setStreetlightBenchmark(StreetlightFlyweightBenchmark.BenchmarkResult streetlightBenchmark) { this.streetlightBenchmark = streetlightBenchmark; }
    }

    public DashboardSummary getSummary() {
        DashboardSummary summary = new DashboardSummary();
        summary.setCityMetrics(zoneHierarchyService.rootCityMetrics());

        List<Complaint> complaints = complaintEscalationService.getAllComplaints();
        summary.setTotalComplaints(complaints.size());
        int resolved = 0;
        int escalated = 0;
        for (Complaint c : complaints) {
            if (c.getStatus() == ComplaintStatus.RESOLVED) resolved++;
            if (c.getStatus() == ComplaintStatus.ESCALATED) escalated++;
        }
        summary.setResolvedComplaints(resolved);
        summary.setEscalatedComplaints(escalated);

        summary.setTotalStreetlights(streetlightFleetService.getTotalStreetlightsCount());
        summary.setStreetlightKwDraw(Math.round(streetlightFleetService.getTotalCurrentKwDraw() * 100.0) / 100.0);
        summary.setActivePoliciesCount((int) policyInterpreterService.getAllPolicies().stream().filter(p -> p.isActive()).count());
        summary.setStreetlightBenchmark(streetlightFleetService.runBenchmark(10000));

        return summary;
    }
}

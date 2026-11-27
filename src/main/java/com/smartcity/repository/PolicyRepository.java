package com.smartcity.repository;

import com.smartcity.model.PolicyRule;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory thread-safe repository managing municipal Policy Rules in DSL (Part E).
 */
public class PolicyRepository {

    private final Map<String, PolicyRule> rulesStore = new ConcurrentHashMap<>();

    public PolicyRepository() {
        seedSampleData();
    }

    public synchronized void seedSampleData() {
        rulesStore.clear();

        save(new PolicyRule(
            "POL-001",
            "Residential Nighttime Noise Limit",
            "Noise Ordinance",
            "Restricts ambient sound levels in residential zones between 22:00 and 06:00 to 55 dB.",
            "zone == 'RESIDENTIAL' AND hour BETWEEN 22 AND 6 AND noiseLevel > 55.0",
            "Warning / Class B Violation",
            "Dispatch automated acoustic warning alert to precinct; issue $250 civil citation if persistent.",
            true
        ));

        save(new PolicyRule(
            "POL-002",
            "Commercial Freight Delivery Window",
            "Traffic & Logistics",
            "Permits heavy transport and freight logistics in commercial avenues exclusively during daytime hours.",
            "zone == 'COMMERCIAL' AND hour BETWEEN 8 AND 17 AND vehicleType == 'TRUCK'",
            "Permitted Operations Window",
            "Grant digital loading zone clearance and apply off-peak road tariff rebate.",
            true
        ));

        save(new PolicyRule(
            "POL-003",
            "Clean Air Congestion Surcharge Zone",
            "Environmental Protection",
            "Enforces congestion pricing when air quality degrades or during peak downtown rush hours.",
            "airQualityAqi > 120 OR (zone == 'DOWNTOWN' AND hour BETWEEN 7 AND 9)",
            "Automated Tariff Trigger",
            "Activate electronic toll gantry with $15 clean air congestion charge; divert non-essential transit.",
            true
        ));

        save(new PolicyRule(
            "POL-004",
            "School Zone Speed & Pedestrian Safety",
            "Traffic Safety",
            "Enforces strict 30 km/h speed threshold in active school precincts between 07:00 and 16:00.",
            "zone == 'SCHOOL' AND hour BETWEEN 7 AND 16 AND speedKmh > 30.0",
            "Class A Traffic Violation",
            "Trigger radar camera capture; issue immediate $350 fine and 3-point demerit notification.",
            true
        ));

        save(new PolicyRule(
            "POL-005",
            "Industrial Severe Smog Containment",
            "Public Health Emergency",
            "Mandates emergency scrubbers and factory power curtailment when particulate AQI exceeds 160.",
            "zone == 'INDUSTRIAL' AND airQualityAqi > 160",
            "Emergency Environmental Hazard",
            "Signal automated industrial circuit breakers to reduce factory load by 40%; notify EPA bureau.",
            true
        ));
    }

    public void save(PolicyRule rule) {
        if (rule != null && rule.getId() != null) {
            rulesStore.put(rule.getId(), rule);
        }
    }

    public PolicyRule findById(String id) {
        if (id == null) return null;
        return rulesStore.get(id.trim());
    }

    public List<PolicyRule> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(rulesStore.values()));
    }

    public void toggleActive(String id) {
        PolicyRule rule = findById(id);
        if (rule != null) {
            rule.setActive(!rule.isActive());
        }
    }
}

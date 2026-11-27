package com.smartcity.repository;

import com.smartcity.model.Complaint;
import com.smartcity.model.ComplaintSeverity;
import com.smartcity.pattern.cor.ComplaintHandler;
import com.smartcity.pattern.cor.EscalationChainFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * In-memory thread-safe repository managing Citizen Incident Complaints (Part C).
 */
public class ComplaintRepository {

    private final Map<String, Complaint> store = new ConcurrentHashMap<>();
    private final AtomicInteger sequence = new AtomicInteger(100);

    public ComplaintRepository() {
        seedSampleData();
    }

    public synchronized void seedSampleData() {
        store.clear();
        sequence.set(100);

        ComplaintHandler chain = EscalationChainFactory.createStandardChain();

        // Sample 1: LOW Severity
        Complaint c1 = new Complaint(
            "CMP-101",
            "Eleanor Wright",
            "+1-555-0192",
            "Maple Terrace 42",
            "Green Valley Eco-Residential District",
            "Public Lighting",
            "Minor flicker noticed on residential pedestrian pole #14 after rain.",
            ComplaintSeverity.LOW
        );
        chain.processComplaint(c1);
        store.put(c1.getId(), c1);

        // Sample 2: MEDIUM Severity
        Complaint c2 = new Complaint(
            "CMP-102",
            "Marcus Brody",
            "+1-555-0248",
            "Market Street Arcade",
            "Downtown Financial & Civic District",
            "Water Infrastructure",
            "Localized potable water pipe leakage leaking onto sidewalk near retail stalls.",
            ComplaintSeverity.MEDIUM
        );
        chain.processComplaint(c2);
        store.put(c2.getId(), c2);

        // Sample 3: HIGH Severity
        Complaint c3 = new Complaint(
            "CMP-103",
            "Dr. Aris Thorne",
            "+1-555-0814",
            "Alan Turing Boulevard 10",
            "Innovation & Technology Park",
            "Electrical Grid",
            "Major power feeder trunk failure cutting primary energization to research servers.",
            ComplaintSeverity.HIGH
        );
        chain.processComplaint(c3);
        store.put(c3.getId(), c3);

        // Sample 4: CRITICAL Severity
        Complaint c4 = new Complaint(
            "CMP-104",
            "Captain Liam O'Connor",
            "+1-555-0991",
            "Dockside Way Pier 7",
            "Harbor & Maritime Logistics Hub",
            "Hazardous Materials / Structural Safety",
            "Ammonia chemical coolant leak detected at maritime refrigerated warehouse with structural crack.",
            ComplaintSeverity.CRITICAL
        );
        chain.processComplaint(c4);
        store.put(c4.getId(), c4);
    }

    public String generateNextId() {
        return "CMP-" + sequence.incrementAndGet();
    }

    public void save(Complaint complaint) {
        if (complaint != null && complaint.getId() != null) {
            store.put(complaint.getId(), complaint);
        }
    }

    public Complaint findById(String id) {
        if (id == null) return null;
        return store.get(id.trim());
    }

    public List<Complaint> findAll() {
        List<Complaint> list = new ArrayList<>(store.values());
        list.sort(Comparator.comparing(Complaint::getDateSubmitted).reversed());
        return Collections.unmodifiableList(list);
    }
}

package com.smartcity.test;

import com.smartcity.model.Complaint;
import com.smartcity.model.ComplaintSeverity;
import com.smartcity.model.ComplaintStatus;
import com.smartcity.pattern.cor.ComplaintHandler;
import com.smartcity.pattern.cor.EscalationChainFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test suite for Part C - Chain of Responsibility Pattern.
 * Verifies dynamic severity routing and full audit trail traceability.
 */
public class ChainOfResponsibilityTest {

    private ComplaintHandler escalationChain;

    @BeforeEach
    public void setUp() {
        escalationChain = EscalationChainFactory.createStandardChain();
    }

    @Test
    @DisplayName("Test LOW severity complaint is resolved at the first tier (Local Staff)")
    public void testLowSeverityComplaint() {
        Complaint complaint = new Complaint(
            "CMP-T01", "Alice Green", "+1-555-1111", "12 Main St", "Downtown", 
            "Litter", "Trash can overflowing on sidewalk.", ComplaintSeverity.LOW
        );

        escalationChain.processComplaint(complaint);

        assertEquals(ComplaintStatus.RESOLVED, complaint.getStatus());
        assertTrue(complaint.getResolvedBy().contains("Local Field Staff"));
        assertEquals(1, complaint.getEscalationHistory().size());
        assertTrue(complaint.getEscalationHistory().get(0).isTerminalResolution());
    }

    @Test
    @DisplayName("Test MEDIUM severity complaint escalates past Local Staff and is resolved by Supervisor")
    public void testMediumSeverityComplaint() {
        Complaint complaint = new Complaint(
            "CMP-T02", "Bob Vance", "+1-555-2222", "34 Market St", "Downtown", 
            "Water", "Pipe leaking on pedestrian walkway.", ComplaintSeverity.MEDIUM
        );

        escalationChain.processComplaint(complaint);

        assertEquals(ComplaintStatus.RESOLVED, complaint.getStatus());
        assertTrue(complaint.getResolvedBy().contains("Municipal Supervisor"));
        assertEquals(2, complaint.getEscalationHistory().size());
        assertFalse(complaint.getEscalationHistory().get(0).isTerminalResolution());
        assertTrue(complaint.getEscalationHistory().get(1).isTerminalResolution());
    }

    @Test
    @DisplayName("Test HIGH severity complaint escalates through Staff and Supervisor to City Manager")
    public void testHighSeverityComplaint() {
        Complaint complaint = new Complaint(
            "CMP-T03", "Carol Danvers", "+1-555-3333", "56 Tech Ave", "Tech Park", 
            "Power Grid", "Major district transformer outage.", ComplaintSeverity.HIGH
        );

        escalationChain.processComplaint(complaint);

        assertEquals(ComplaintStatus.RESOLVED, complaint.getStatus());
        assertTrue(complaint.getResolvedBy().contains("City Executive Manager"));
        assertEquals(3, complaint.getEscalationHistory().size());
        assertFalse(complaint.getEscalationHistory().get(0).isTerminalResolution());
        assertFalse(complaint.getEscalationHistory().get(1).isTerminalResolution());
        assertTrue(complaint.getEscalationHistory().get(2).isTerminalResolution());
    }

    @Test
    @DisplayName("Test CRITICAL severity complaint reaches the Emergency Directorate")
    public void testCriticalSeverityComplaint() {
        Complaint complaint = new Complaint(
            "CMP-T04", "David Clark", "+1-555-4444", "Pier 9", "Harbor", 
            "Life Safety", "Ammonia chemical spill at cold storage.", ComplaintSeverity.CRITICAL
        );

        escalationChain.processComplaint(complaint);

        assertEquals(ComplaintStatus.RESOLVED, complaint.getStatus());
        assertTrue(complaint.getResolvedBy().contains("Emergency Response Director"));
        assertEquals(4, complaint.getEscalationHistory().size());
        assertTrue(complaint.getFinalResolutionNotes().contains("CRISIS PROTOCOL"));
    }
}

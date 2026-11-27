package com.smartcity.service;

import com.smartcity.model.Complaint;
import com.smartcity.model.ComplaintSeverity;
import com.smartcity.pattern.cor.ComplaintHandler;
import com.smartcity.pattern.cor.EscalationChainFactory;
import com.smartcity.repository.ComplaintRepository;

import java.util.List;

/**
 * Service managing citizen incident complaints and executing the Chain of Responsibility (Part C).
 */
public class ComplaintEscalationService {

    private final ComplaintRepository complaintRepository;

    public ComplaintEscalationService(ComplaintRepository complaintRepository) {
        this.complaintRepository = complaintRepository;
    }

    /**
     * Lodges a new citizen complaint and dispatches it through the escalation chain.
     */
    public Complaint lodgeAndProcessComplaint(String citizenName, String contact, String address, 
                                             String district, String category, String description, 
                                             ComplaintSeverity severity) {
        String id = complaintRepository.generateNextId();
        Complaint complaint = new Complaint(id, citizenName, contact, address, district, category, description, severity);

        // Process dynamically through the Chain of Responsibility
        ComplaintHandler chain = EscalationChainFactory.createStandardChain();
        chain.processComplaint(complaint);

        // Save with full escalation history
        complaintRepository.save(complaint);
        return complaint;
    }

    /**
     * Reprocesses an existing complaint through the chain.
     */
    public Complaint reprocessComplaint(String complaintId) {
        Complaint complaint = complaintRepository.findById(complaintId);
        if (complaint != null) {
            ComplaintHandler chain = EscalationChainFactory.createStandardChain();
            chain.processComplaint(complaint);
            complaintRepository.save(complaint);
        }
        return complaint;
    }

    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    public Complaint getComplaintById(String id) {
        return complaintRepository.findById(id);
    }

    public void resetComplaints() {
        complaintRepository.seedSampleData();
    }

    public ComplaintRepository getComplaintRepository() {
        return complaintRepository;
    }
}

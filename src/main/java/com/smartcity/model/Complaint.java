package com.smartcity.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Domain entity representing a citizen incident or complaint.
 * Processed dynamically by the Chain of Responsibility handlers.
 */
public class Complaint implements Serializable {
    private static final long serialVersionUID = 1L;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private String id;
    private String citizenName;
    private String contactNumber;
    private String locationAddress;
    private String district;
    private String category;
    private String description;
    private ComplaintSeverity severity;
    private ComplaintStatus status;
    private LocalDateTime dateSubmitted;
    private LocalDateTime dateResolved;
    private String resolvedBy;
    private String finalResolutionNotes;
    private List<EscalationLogEntry> escalationHistory;

    public Complaint() {
        this.dateSubmitted = LocalDateTime.now();
        this.status = ComplaintStatus.SUBMITTED;
        this.escalationHistory = new ArrayList<>();
    }

    public Complaint(String id, String citizenName, String contactNumber, String locationAddress, 
                     String district, String category, String description, ComplaintSeverity severity) {
        this.id = id;
        this.citizenName = citizenName;
        this.contactNumber = contactNumber;
        this.locationAddress = locationAddress;
        this.district = district;
        this.category = category;
        this.description = description;
        this.severity = severity;
        this.status = ComplaintStatus.SUBMITTED;
        this.dateSubmitted = LocalDateTime.now();
        this.escalationHistory = new ArrayList<>();
    }

    public void addEscalationLog(EscalationLogEntry entry) {
        if (this.escalationHistory == null) {
            this.escalationHistory = new ArrayList<>();
        }
        this.escalationHistory.add(entry);
    }

    public String getFormattedSubmittedDate() {
        return dateSubmitted != null ? dateSubmitted.format(FORMATTER) : "";
    }

    public String getFormattedResolvedDate() {
        return dateResolved != null ? dateResolved.format(FORMATTER) : "-";
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCitizenName() {
        return citizenName;
    }

    public void setCitizenName(String citizenName) {
        this.citizenName = citizenName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getLocationAddress() {
        return locationAddress;
    }

    public void setLocationAddress(String locationAddress) {
        this.locationAddress = locationAddress;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ComplaintSeverity getSeverity() {
        return severity;
    }

    public void setSeverity(ComplaintSeverity severity) {
        this.severity = severity;
    }

    public ComplaintStatus getStatus() {
        return status;
    }

    public void setStatus(ComplaintStatus status) {
        this.status = status;
    }

    public LocalDateTime getDateSubmitted() {
        return dateSubmitted;
    }

    public void setDateSubmitted(LocalDateTime dateSubmitted) {
        this.dateSubmitted = dateSubmitted;
    }

    public LocalDateTime getDateResolved() {
        return dateResolved;
    }

    public void setDateResolved(LocalDateTime dateResolved) {
        this.dateResolved = dateResolved;
    }

    public String getResolvedBy() {
        return resolvedBy;
    }

    public void setResolvedBy(String resolvedBy) {
        this.resolvedBy = resolvedBy;
    }

    public String getFinalResolutionNotes() {
        return finalResolutionNotes;
    }

    public void setFinalResolutionNotes(String finalResolutionNotes) {
        this.finalResolutionNotes = finalResolutionNotes;
    }

    public List<EscalationLogEntry> getEscalationHistory() {
        return escalationHistory;
    }

    public void setEscalationHistory(List<EscalationLogEntry> escalationHistory) {
        this.escalationHistory = escalationHistory;
    }
}

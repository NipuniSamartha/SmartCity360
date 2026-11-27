package com.smartcity.controller;

import com.smartcity.context.AppContext;
import com.smartcity.model.Complaint;
import com.smartcity.model.ComplaintSeverity;
import com.smartcity.service.ComplaintEscalationService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * Controller servlet for Citizen Complaint Escalation (Part C - Chain of Responsibility Pattern).
 */
@WebServlet(name = "ComplaintServlet", urlPatterns = {"/complaints"})
public class ComplaintServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        ComplaintEscalationService service = AppContext.getInstance().getComplaintEscalationService();
        List<Complaint> complaints = service.getAllComplaints();

        String detailId = request.getParameter("id");
        if (detailId != null && !detailId.trim().isEmpty()) {
            Complaint selected = service.getComplaintById(detailId);
            request.setAttribute("selectedComplaint", selected);
        }

        request.setAttribute("complaints", complaints);
        request.setAttribute("activePage", "complaints");
        request.getRequestDispatcher("/WEB-INF/views/complaints.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        ComplaintEscalationService service = AppContext.getInstance().getComplaintEscalationService();
        String action = request.getParameter("action");

        if ("lodge".equalsIgnoreCase(action)) {
            try {
                String citizenName = request.getParameter("citizenName");
                String contactNumber = request.getParameter("contactNumber");
                String locationAddress = request.getParameter("locationAddress");
                String district = request.getParameter("district");
                String category = request.getParameter("category");
                String description = request.getParameter("description");
                String severityStr = request.getParameter("severity");

                ComplaintSeverity severity = ComplaintSeverity.valueOf(severityStr.toUpperCase().trim());

                Complaint processed = service.lodgeAndProcessComplaint(
                    citizenName, contactNumber, locationAddress, district, category, description, severity
                );

                request.setAttribute("successMessage", "Incident " + processed.getId() + " lodged and dynamically dispatched through Chain of Responsibility! Status: " + processed.getStatus().getLabel());
                request.setAttribute("selectedComplaint", processed);
            } catch (Exception e) {
                request.setAttribute("errorMessage", "Error lodging complaint: " + e.getMessage());
            }
        } else if ("reprocess".equalsIgnoreCase(action)) {
            String complaintId = request.getParameter("complaintId");
            Complaint reprocessed = service.reprocessComplaint(complaintId);
            if (reprocessed != null) {
                request.setAttribute("successMessage", "Complaint " + complaintId + " re-evaluated through the handler chain.");
                request.setAttribute("selectedComplaint", reprocessed);
            }
        }

        doGet(request, response);
    }
}

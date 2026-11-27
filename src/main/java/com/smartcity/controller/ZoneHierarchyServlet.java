package com.smartcity.controller;

import com.smartcity.context.AppContext;
import com.smartcity.model.ZoneMetrics;
import com.smartcity.pattern.composite.ZoneComponent;
import com.smartcity.service.ZoneHierarchyService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Controller servlet for Hierarchical Structure of Smart Zones (Part B - Composite Pattern).
 */
@WebServlet(name = "ZoneHierarchyServlet", urlPatterns = {"/zone-hierarchy"})
public class ZoneHierarchyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        ZoneHierarchyService service = AppContext.getInstance().getZoneHierarchyService();
        ZoneComponent rootCity = service.getRootCity();
        ZoneMetrics overallMetrics = rootCity.getAggregatedMetrics();

        request.setAttribute("rootCity", rootCity);
        request.setAttribute("overallMetrics", overallMetrics);
        request.setAttribute("activePage", "zone-hierarchy");

        request.getRequestDispatcher("/WEB-INF/views/zone-hierarchy.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        ZoneHierarchyService service = AppContext.getInstance().getZoneHierarchyService();
        String action = request.getParameter("action");
        String targetZoneId = request.getParameter("zoneId");

        if ("shutdown".equalsIgnoreCase(action)) {
            boolean success = service.executePowerShutdown(targetZoneId);
            ZoneComponent target = service.findZoneById(targetZoneId);
            String name = (target != null) ? target.getName() : targetZoneId;
            if (success) {
                request.setAttribute("successMessage", "Uniform Command Executed: Power shut down across " + name + " and all nested descendants.");
            } else {
                request.setAttribute("errorMessage", "Failed to shutdown power: Zone " + targetZoneId + " not found.");
            }
        } else if ("restore".equalsIgnoreCase(action)) {
            boolean success = service.executePowerRestoration(targetZoneId);
            ZoneComponent target = service.findZoneById(targetZoneId);
            String name = (target != null) ? target.getName() : targetZoneId;
            if (success) {
                request.setAttribute("successMessage", "Uniform Command Executed: Grid energization restored to " + name + " and all nested facilities.");
            } else {
                request.setAttribute("errorMessage", "Failed to restore power: Zone " + targetZoneId + " not found.");
            }
        } else if ("addBuilding".equalsIgnoreCase(action)) {
            try {
                String streetId = request.getParameter("streetId");
                String buildingId = request.getParameter("buildingId");
                String name = request.getParameter("buildingName");
                String use = request.getParameter("buildingUse");
                double normalKw = Double.parseDouble(request.getParameter("normalKw"));
                double standbyKw = Double.parseDouble(request.getParameter("standbyKw"));
                int sensors = Integer.parseInt(request.getParameter("sensors"));
                double backupKw = Double.parseDouble(request.getParameter("backupKw"));

                boolean added = service.addBuilding(streetId, buildingId, name, use, normalKw, standbyKw, sensors, backupKw);
                if (added) {
                    request.setAttribute("successMessage", "New Building Leaf (" + name + ") dynamically registered into composite street " + streetId + ".");
                } else {
                    request.setAttribute("errorMessage", "Could not add building: Street not found with ID " + streetId);
                }
            } catch (Exception e) {
                request.setAttribute("errorMessage", "Invalid building parameter input: " + e.getMessage());
            }
        }

        doGet(request, response);
    }
}

package com.smartcity.controller;

import com.smartcity.context.AppContext;
import com.smartcity.model.LightStatus;
import com.smartcity.pattern.flyweight.StreetlightContext;
import com.smartcity.pattern.flyweight.StreetlightFlyweightBenchmark;
import com.smartcity.service.StreetlightFleetService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * Controller servlet for Smart Streetlight Fleet Management & Flyweight Benchmarking (Part D).
 */
@WebServlet(name = "StreetlightServlet", urlPatterns = {"/streetlights"})
public class StreetlightServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        StreetlightFleetService service = AppContext.getInstance().getStreetlightFleetService();

        String districtFilter = request.getParameter("district");
        if (districtFilter == null || districtFilter.trim().isEmpty()) {
            districtFilter = "ALL";
        }

        List<StreetlightContext> streetlights = service.getFleet(districtFilter);
        List<StreetlightFlyweightBenchmark.BenchmarkResult> benchmarkSuite = service.runComparativeSuite();

        request.setAttribute("streetlights", streetlights);
        request.setAttribute("selectedDistrict", districtFilter);
        request.setAttribute("registeredModels", service.getRegisteredModels());
        request.setAttribute("flyweightPoolSize", service.getFlyweightPoolSize());
        request.setAttribute("totalCount", service.getTotalStreetlightsCount());
        request.setAttribute("totalKw", Math.round(service.getTotalCurrentKwDraw() * 100.0) / 100.0);
        request.setAttribute("benchmarkSuite", benchmarkSuite);
        request.setAttribute("activePage", "streetlights");

        request.getRequestDispatcher("/WEB-INF/views/streetlights.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        StreetlightFleetService service = AppContext.getInstance().getStreetlightFleetService();
        String action = request.getParameter("action");

        if ("updateSingle".equalsIgnoreCase(action)) {
            String lightId = request.getParameter("lightId");
            int brightness = Integer.parseInt(request.getParameter("brightness"));
            LightStatus status = LightStatus.valueOf(request.getParameter("status"));

            boolean ok = service.updateSingleLight(lightId, brightness, status);
            if (ok) {
                request.setAttribute("successMessage", "Streetlight " + lightId + " updated via Flyweight operation.");
            } else {
                request.setAttribute("errorMessage", "Streetlight not found: " + lightId);
            }
        } else if ("updateDistrict".equalsIgnoreCase(action)) {
            String district = request.getParameter("district");
            int brightness = Integer.parseInt(request.getParameter("brightness"));
            LightStatus status = LightStatus.valueOf(request.getParameter("status"));

            service.updateDistrict(district, brightness, status);
            request.setAttribute("successMessage", "Batch command executed across " + district + " district: Brightness=" + brightness + "%, Status=" + status.name());
        } else if ("deploy".equalsIgnoreCase(action)) {
            try {
                String id = request.getParameter("lightId");
                String district = request.getParameter("district");
                String street = request.getParameter("streetName");
                double lat = Double.parseDouble(request.getParameter("latitude"));
                double lon = Double.parseDouble(request.getParameter("longitude"));
                String modelCode = request.getParameter("modelCode");

                boolean ok = service.deployNewStreetlight(id, district, street, lat, lon, modelCode);
                if (ok) {
                    request.setAttribute("successMessage", "New Streetlight " + id + " deployed referencing shared Flyweight model " + modelCode + ".");
                } else {
                    request.setAttribute("errorMessage", "Invalid Flyweight model code: " + modelCode);
                }
            } catch (Exception e) {
                request.setAttribute("errorMessage", "Deployment error: " + e.getMessage());
            }
        }

        doGet(request, response);
    }
}

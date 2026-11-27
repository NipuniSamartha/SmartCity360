package com.smartcity.controller;

import com.smartcity.context.AppContext;
import com.smartcity.model.EnergyPayload;
import com.smartcity.model.StreamProcessingResult;
import com.smartcity.service.EnergySecurityService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

/**
 * Controller servlet for Dynamic Security Wrappers on Data Streams (Part A - Decorator Pattern).
 */
@WebServlet(name = "SecurityStreamServlet", urlPatterns = {"/security-stream"})
public class SecurityStreamServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        EnergySecurityService service = AppContext.getInstance().getEnergySecurityService();
        List<EnergyPayload> sampleMeters = service.getEnergyRepository().findAll();

        request.setAttribute("sampleMeters", sampleMeters);
        request.setAttribute("activePage", "security-stream");

        // Set default sample payload if not already present
        if (request.getAttribute("rawPayload") == null && !sampleMeters.isEmpty()) {
            request.setAttribute("selectedMeterId", sampleMeters.get(0).getMeterId());
            request.setAttribute("rawPayload", sampleMeters.get(0).toJsonString());
        }

        request.getRequestDispatcher("/WEB-INF/views/security-stream.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        EnergySecurityService service = AppContext.getInstance().getEnergySecurityService();

        String action = request.getParameter("action");
        String meterId = request.getParameter("meterId");
        boolean auth = "true".equalsIgnoreCase(request.getParameter("enableAuth"));
        boolean encrypt = "true".equalsIgnoreCase(request.getParameter("enableEncrypt"));
        boolean compress = "true".equalsIgnoreCase(request.getParameter("enableCompress"));

        if (meterId == null || meterId.trim().isEmpty()) {
            meterId = "MTR-DOWNTOWN-101";
        }

        StreamProcessingResult result;
        if ("decode".equalsIgnoreCase(action)) {
            String securedPayload = request.getParameter("securedPayload");
            result = service.decodeIncomingStream(meterId, securedPayload, auth, encrypt, compress);
            request.setAttribute("decodeResult", result);
            request.setAttribute("securedPayload", securedPayload);
        } else {
            // Default: encode / transmit
            String rawPayload = request.getParameter("rawPayload");
            if (rawPayload == null || rawPayload.trim().isEmpty()) {
                EnergyPayload sample = service.getEnergyRepository().findById(meterId);
                rawPayload = sample != null ? sample.toJsonString() : "{\"meterId\":\"" + meterId + "\",\"kwh\":125.4}";
            }
            result = service.processOutgoingStream(meterId, rawPayload, auth, encrypt, compress);
            request.setAttribute("encodeResult", result);
            request.setAttribute("rawPayload", rawPayload);
            request.setAttribute("securedPayload", result.getProcessedData());
        }

        request.setAttribute("selectedMeterId", meterId);
        request.setAttribute("enableAuth", auth);
        request.setAttribute("enableEncrypt", encrypt);
        request.setAttribute("enableCompress", compress);

        doGet(request, response);
    }
}

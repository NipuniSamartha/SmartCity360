package com.smartcity.controller;

import com.smartcity.context.AppContext;
import com.smartcity.model.PolicyEvaluationResult;
import com.smartcity.model.PolicyRule;
import com.smartcity.pattern.interpreter.PolicyContext;
import com.smartcity.service.PolicyInterpreterService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller servlet for Municipal Policy Rules & DSL Interpreter (Part E).
 */
@WebServlet(name = "PolicyServlet", urlPatterns = {"/policies"})
public class PolicyServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        PolicyInterpreterService service = AppContext.getInstance().getPolicyInterpreterService();
        List<PolicyRule> policies = service.getAllPolicies();

        // Default telemetry context parameters
        if (request.getAttribute("zone") == null) {
            request.setAttribute("zone", "RESIDENTIAL");
            request.setAttribute("hour", 23);
            request.setAttribute("noiseLevel", 64.5);
            request.setAttribute("isWeekend", false);
            request.setAttribute("vehicleType", "TRUCK");
            request.setAttribute("airQualityAqi", 95);
            request.setAttribute("speedKmh", 45.0);
        }

        request.setAttribute("policies", policies);
        request.setAttribute("activePage", "policies");
        request.getRequestDispatcher("/WEB-INF/views/policies.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        PolicyInterpreterService service = AppContext.getInstance().getPolicyInterpreterService();
        String action = request.getParameter("action");

        // Parse context telemetry from form
        String zone = request.getParameter("zone");
        int hour = Integer.parseInt(request.getParameter("hour"));
        double noiseLevel = Double.parseDouble(request.getParameter("noiseLevel"));
        boolean isWeekend = "true".equalsIgnoreCase(request.getParameter("isWeekend"));
        String vehicleType = request.getParameter("vehicleType");
        int aqi = Integer.parseInt(request.getParameter("airQualityAqi"));
        double speed = Double.parseDouble(request.getParameter("speedKmh"));

        PolicyContext context = new PolicyContext(zone, hour, noiseLevel, isWeekend, vehicleType, aqi, speed);

        request.setAttribute("zone", zone);
        request.setAttribute("hour", hour);
        request.setAttribute("noiseLevel", noiseLevel);
        request.setAttribute("isWeekend", isWeekend);
        request.setAttribute("vehicleType", vehicleType);
        request.setAttribute("airQualityAqi", aqi);
        request.setAttribute("speedKmh", speed);

        if ("evaluateAll".equalsIgnoreCase(action)) {
            List<PolicyEvaluationResult> results = service.evaluateAll(context);
            request.setAttribute("evaluationResults", results);
            request.setAttribute("successMessage", "All " + results.size() + " active municipal policy DSL rules interpreted against ambient context.");
        } else if ("evaluateCustom".equalsIgnoreCase(action)) {
            String customDsl = request.getParameter("customDsl");
            PolicyEvaluationResult customResult = service.evaluateCustomDsl(customDsl, context);
            List<PolicyEvaluationResult> results = new ArrayList<>();
            results.add(customResult);
            request.setAttribute("evaluationResults", results);
            request.setAttribute("customDsl", customDsl);
            request.setAttribute("successMessage", "Custom policy DSL rule interpreted: Result = " + customResult.getResultStatus());
        } else if ("toggle".equalsIgnoreCase(action)) {
            String ruleId = request.getParameter("ruleId");
            service.toggleActive(ruleId);
            request.setAttribute("successMessage", "Rule " + ruleId + " active status toggled.");
        } else if ("addPolicy".equalsIgnoreCase(action)) {
            try {
                String id = request.getParameter("ruleId");
                String name = request.getParameter("ruleName");
                String cat = request.getParameter("category");
                String desc = request.getParameter("description");
                String dsl = request.getParameter("dslExpression");
                String sev = request.getParameter("severity");
                String actionStr = request.getParameter("penaltyOrAction");

                PolicyRule rule = new PolicyRule(id, name, cat, desc, dsl, sev, actionStr, true);
                service.addPolicy(rule);
                request.setAttribute("successMessage", "New Policy Rule " + id + " registered and ready for DSL interpretation.");
            } catch (Exception e) {
                request.setAttribute("errorMessage", "Error adding policy: " + e.getMessage());
            }
        }

        doGet(request, response);
    }
}

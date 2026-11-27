package com.smartcity.controller;

import com.smartcity.context.AppContext;
import com.smartcity.service.DashboardService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Controller servlet for the main SmartCity360 executive dashboard.
 */
@WebServlet(name = "DashboardServlet", urlPatterns = {"", "/dashboard"})
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        DashboardService dashboardService = AppContext.getInstance().getDashboardService();
        DashboardService.DashboardSummary summary = dashboardService.getSummary();

        request.setAttribute("summary", summary);
        request.setAttribute("activePage", "dashboard");
        request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
    }
}

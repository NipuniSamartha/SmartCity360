package com.smartcity.controller;

import com.smartcity.context.AppContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

/**
 * Utility controller to reset all in-memory repository states back to pristine sample data.
 */
@WebServlet(name = "DemoDataResetServlet", urlPatterns = {"/reset-demo-data"})
public class DemoDataResetServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doPost(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        AppContext.getInstance().resetAllData();
        request.getSession().setAttribute("flashSuccess", "System data reset complete! All repositories reloaded with pristine demo datasets.");
        response.sendRedirect(request.getContextPath() + "/dashboard");
    }
}

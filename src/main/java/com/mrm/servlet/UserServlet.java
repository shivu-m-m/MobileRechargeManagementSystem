package com.mrm.servlet;

import java.io.IOException;

import com.mrm.pojo.Customer;
import com.mrm.pojo.Plans;
import com.mrm.pojo.RechargeTransaction;
import com.mrm.service.PlansService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(urlPatterns = {"/getPlans", "/recharge"})
public class UserServlet extends HttpServlet {
    private final PlansService plansService = new PlansService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String path = request.getServletPath();

        if ("/getPlans".equals(path)) {
            showPlans(request, response);
        } else {
            confirmRecharge(request, response);
        }
    }

    private void showPlans(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String mobile = request.getParameter("phone");
        String operator = request.getParameter("operator");
        if (name == null || !name.trim().matches("[\\p{L}][\\p{L} .'-]{0,59}")
                || mobile == null || !mobile.matches("[6-9][0-9]{9}")
                || operator == null || plansService.getPlansForOperator(operator).isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Please enter valid customer details.");
            return;
        }

        request.setAttribute("name", name.trim());
        request.setAttribute("phone", mobile);
        request.setAttribute("operator", operator);
        request.setAttribute("plans", plansService.getPlansForOperator(operator));
        request.getRequestDispatcher("/plans.jsp").forward(request, response);
    }

    private void confirmRecharge(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String name = request.getParameter("name");
        String mobile = request.getParameter("phone");
        String operator = request.getParameter("operator");
        try {
            int planId = Integer.parseInt(request.getParameter("planId"));
            Plans plan = plansService.findPlan(planId, operator).orElse(null);
            if (name == null || !name.trim().matches("[\\p{L}][\\p{L} .'-]{0,59}")
                    || mobile == null || !mobile.matches("[6-9][0-9]{9}")
                    || plan == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Please select a valid recharge plan.");
                return;
            }
            Customer customer = new Customer(name.trim(), mobile, operator);
            request.setAttribute("transaction", new RechargeTransaction(customer, plan));
            request.getRequestDispatcher("/confirmation.jsp").forward(request, response);
        } catch (NumberFormatException exception) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Please select a valid recharge plan.");
        }
    }
}

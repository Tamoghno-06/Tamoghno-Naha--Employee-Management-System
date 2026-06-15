package com.ems.servlet;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/admin/dashboard")
public class DashboardServlet extends HttpServlet {
    private static final int PAGE_SIZE = 10;
    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int page = parsePositiveInt(req.getParameter("page"), 1);
        String sortBy = req.getParameter("sortBy");
        String sortOrder = req.getParameter("sortOrder");

        try {
            int total = employeeDAO.getTotalCount();
            int totalPages = Math.max(1, (int) Math.ceil((double) total / PAGE_SIZE));
            if (page > totalPages) {
                page = totalPages;
            }

            List<Employee> employees = employeeDAO.getEmployees(page, PAGE_SIZE, sortBy, sortOrder);
            req.setAttribute("employees", employees);
            req.setAttribute("currentPage", page);
            req.setAttribute("totalPages", totalPages);
            req.setAttribute("totalCount", total);
            req.setAttribute("sortBy", sortBy == null ? "name" : sortBy);
            req.setAttribute("sortOrder", sortOrder == null ? "ASC" : sortOrder);
            req.setAttribute("success", req.getParameter("success"));

            req.getRequestDispatcher("/admin/dashboard.jsp").forward(req, resp);
        } catch (SQLException e) {
            req.setAttribute("error", "Failed to load employees: " + e.getMessage());
            req.getRequestDispatcher("/admin/dashboard.jsp").forward(req, resp);
        }
    }

    private int parsePositiveInt(String value, int defaultValue) {
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        try {
            int parsed = Integer.parseInt(value);
            return parsed > 0 ? parsed : defaultValue;
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}

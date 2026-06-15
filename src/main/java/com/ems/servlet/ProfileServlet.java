package com.ems.servlet;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/employee/profile")
public class ProfileServlet extends HttpServlet {
    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Integer employeeId = session == null ? null : (Integer) session.getAttribute("employeeId");

        if (employeeId == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        try {
            Employee employee = employeeDAO.getById(employeeId);
            if (employee == null) {
                req.setAttribute("error", "Employee profile not found");
            } else {
                req.setAttribute("employee", employee);
            }
            req.getRequestDispatcher("/employee/profile.jsp").forward(req, resp);
        } catch (SQLException e) {
            req.setAttribute("error", "Failed to load profile: " + e.getMessage());
            req.getRequestDispatcher("/employee/profile.jsp").forward(req, resp);
        }
    }
}

package com.ems.servlet;

import com.ems.dao.EmployeeDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/deleteEmployee")
public class DeleteEmployeeServlet extends HttpServlet {
    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int id = parseId(req.getParameter("id"));
        if (id <= 0) {
            resp.sendRedirect(req.getContextPath() + "/admin/dashboard?error=Invalid+employee+id");
            return;
        }

        try {
            if (employeeDAO.deleteEmployee(id)) {
                resp.sendRedirect(req.getContextPath() + "/admin/dashboard?success=Employee+deleted+successfully");
            } else {
                resp.sendRedirect(req.getContextPath() + "/admin/dashboard?error=Employee+not+found");
            }
        } catch (SQLException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/dashboard?error=Failed+to+delete+employee");
        }
    }

    private int parseId(String value) {
        if (value == null || value.isBlank()) {
            return -1;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

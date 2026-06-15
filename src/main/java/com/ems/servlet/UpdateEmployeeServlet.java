package com.ems.servlet;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import com.ems.util.EmailUtil;
import com.ems.util.EmployeeValidator;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/editEmployee")
public class UpdateEmployeeServlet extends HttpServlet {
    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = parseId(req.getParameter("id"));
        if (id <= 0) {
            resp.sendRedirect(req.getContextPath() + "/admin/dashboard?error=Invalid+employee+id");
            return;
        }

        try {
            Employee employee = employeeDAO.getById(id);
            if (employee == null) {
                resp.sendRedirect(req.getContextPath() + "/admin/dashboard?error=Employee+not+found");
                return;
            }
            req.setAttribute("employee", employee);
            req.getRequestDispatcher("/admin/editEmployee.jsp").forward(req, resp);
        } catch (SQLException e) {
            resp.sendRedirect(req.getContextPath() + "/admin/dashboard?error=Failed+to+load+employee");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Employee employee = buildEmployeeFromRequest(req);
        String validationError = EmployeeValidator.validate(employee);

        if (employee.getId() <= 0) {
            validationError = "Invalid employee id";
        }

        if (validationError != null) {
            req.setAttribute("error", validationError);
            req.setAttribute("employee", employee);
            req.getRequestDispatcher("/admin/editEmployee.jsp").forward(req, resp);
            return;
        }

        try {
            if (employeeDAO.updateEmployee(employee)) {
                EmailUtil.sendNotification(
                        employee.getEmail(),
                        "Employee Record Updated",
                        "Hello " + employee.getName() + ", your employee profile has been updated.");
                resp.sendRedirect(req.getContextPath() + "/admin/dashboard?success=Employee+updated+successfully");
            } else {
                req.setAttribute("error", "Employee not found or no changes made");
                req.setAttribute("employee", employee);
                req.getRequestDispatcher("/admin/editEmployee.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            req.setAttribute("error", "Database error: " + e.getMessage());
            req.setAttribute("employee", employee);
            req.getRequestDispatcher("/admin/editEmployee.jsp").forward(req, resp);
        }
    }

    private Employee buildEmployeeFromRequest(HttpServletRequest req) {
        Employee employee = new Employee();
        employee.setId(parseId(req.getParameter("id")));
        employee.setName(req.getParameter("name"));
        employee.setEmail(req.getParameter("email"));
        employee.setDepartment(req.getParameter("department"));

        try {
            employee.setSalary(Double.parseDouble(req.getParameter("salary")));
        } catch (NumberFormatException e) {
            employee.setSalary(-1);
        }
        return employee;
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

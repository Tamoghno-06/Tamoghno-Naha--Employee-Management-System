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

@WebServlet("/admin/addEmployee")
public class AddEmployeeServlet extends HttpServlet {
    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/admin/addEmployee.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Employee employee = buildEmployeeFromRequest(req);
        String validationError = EmployeeValidator.validate(employee);

        if (validationError != null) {
            req.setAttribute("error", validationError);
            req.setAttribute("employee", employee);
            req.getRequestDispatcher("/admin/addEmployee.jsp").forward(req, resp);
            return;
        }

        try {
            if (employeeDAO.addEmployee(employee)) {
                EmailUtil.sendNotification(
                        employee.getEmail(),
                        "Welcome to the Company",
                        "Hello " + employee.getName() + ", your employee record has been created.");
                resp.sendRedirect(req.getContextPath() + "/admin/dashboard?success=Employee+added+successfully");
            } else {
                req.setAttribute("error", "Failed to add employee");
                req.setAttribute("employee", employee);
                req.getRequestDispatcher("/admin/addEmployee.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            req.setAttribute("error", "Database error: " + e.getMessage());
            req.setAttribute("employee", employee);
            req.getRequestDispatcher("/admin/addEmployee.jsp").forward(req, resp);
        }
    }

    private Employee buildEmployeeFromRequest(HttpServletRequest req) {
        Employee employee = new Employee();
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
}

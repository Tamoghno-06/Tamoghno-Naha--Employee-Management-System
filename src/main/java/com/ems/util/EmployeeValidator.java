package com.ems.util;

import com.ems.model.Employee;

public final class EmployeeValidator {
    private EmployeeValidator() {
    }

    public static String validate(Employee employee) {
        if (employee.getName() == null || employee.getName().trim().isEmpty()) {
            return "Name is required";
        }
        if (employee.getEmail() == null || !employee.getEmail().matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            return "Invalid email address";
        }
        if (employee.getDepartment() == null || employee.getDepartment().trim().isEmpty()) {
            return "Department is required";
        }
        if (employee.getSalary() <= 0) {
            return "Salary must be positive";
        }
        return null;
    }
}

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.ems.model.Employee" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Employee</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
<%
    Employee employee = (Employee) request.getAttribute("employee");
%>
<header class="topbar">
    <div>
        <h1>Edit Employee</h1>
        <p>Update employee record</p>
    </div>
    <a class="btn btn-secondary" href="<%= request.getContextPath() %>/admin/dashboard">Back to Dashboard</a>
</header>

<main class="container narrow">
    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error"><%= request.getAttribute("error") %></div>
    <% } %>

    <% if (employee != null) { %>
    <form action="<%= request.getContextPath() %>/admin/editEmployee" method="post" class="form-card">
        <input type="hidden" name="id" value="<%= employee.getId() %>">

        <label for="name">Name</label>
        <input type="text" id="name" name="name" required value="<%= employee.getName() %>">

        <label for="email">Email</label>
        <input type="email" id="email" name="email" required value="<%= employee.getEmail() %>">

        <label for="department">Department</label>
        <input type="text" id="department" name="department" required value="<%= employee.getDepartment() %>">

        <label for="salary">Salary</label>
        <input type="number" id="salary" name="salary" step="0.01" min="0" required value="<%= employee.getSalary() %>">

        <button type="submit" class="btn btn-primary">Update Employee</button>
    </form>
    <% } %>
</main>
</body>
</html>

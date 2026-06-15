<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.ems.model.Employee" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Profile</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
<%
    Employee employee = (Employee) request.getAttribute("employee");
%>
<header class="topbar">
    <div>
        <h1>My Profile</h1>
        <p>Welcome, <%= session.getAttribute("username") %></p>
    </div>
    <a class="btn btn-secondary" href="<%= request.getContextPath() %>/logout">Logout</a>
</header>

<main class="container narrow">
    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error"><%= request.getAttribute("error") %></div>
    <% } %>

    <% if (employee != null) { %>
    <div class="profile-card">
        <div class="profile-row">
            <span class="label">Employee ID</span>
            <span class="value"><%= employee.getId() %></span>
        </div>
        <div class="profile-row">
            <span class="label">Name</span>
            <span class="value"><%= employee.getName() %></span>
        </div>
        <div class="profile-row">
            <span class="label">Email</span>
            <span class="value"><%= employee.getEmail() %></span>
        </div>
        <div class="profile-row">
            <span class="label">Department</span>
            <span class="value"><%= employee.getDepartment() %></span>
        </div>
        <div class="profile-row">
            <span class="label">Salary</span>
            <span class="value">$<%= String.format("%.2f", employee.getSalary()) %></span>
        </div>
        <% if (employee.getCreatedAt() != null) { %>
        <div class="profile-row">
            <span class="label">Joined</span>
            <span class="value"><%= employee.getCreatedAt() %></span>
        </div>
        <% } %>
    </div>
    <% } %>
</main>
</body>
</html>

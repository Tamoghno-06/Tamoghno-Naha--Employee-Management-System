<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ems.model.Employee" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>
<%
    String sortBy = request.getAttribute("sortBy") != null ? (String) request.getAttribute("sortBy") : "name";
    String sortOrder = request.getAttribute("sortOrder") != null ? (String) request.getAttribute("sortOrder") : "ASC";
    int currentPage = request.getAttribute("currentPage") != null ? (Integer) request.getAttribute("currentPage") : 1;
    int totalPages = request.getAttribute("totalPages") != null ? (Integer) request.getAttribute("totalPages") : 1;
    int totalCount = request.getAttribute("totalCount") != null ? (Integer) request.getAttribute("totalCount") : 0;
    List<Employee> employees = (List<Employee>) request.getAttribute("employees");
%>
<header class="topbar">
    <div>
        <h1>Admin Dashboard</h1>
        <p>Welcome, <%= session.getAttribute("username") %></p>
    </div>
    <div class="topbar-actions">
        <a class="btn btn-primary" href="<%= request.getContextPath() %>/admin/addEmployee">Add Employee</a>
        <a class="btn btn-secondary" href="<%= request.getContextPath() %>/logout">Logout</a>
    </div>
</header>

<main class="container">
    <% if (request.getAttribute("success") != null) { %>
        <div class="alert alert-success"><%= request.getAttribute("success") %></div>
    <% } %>
    <% if (request.getParameter("success") != null) { %>
        <div class="alert alert-success"><%= request.getParameter("success") %></div>
    <% } %>
    <% if (request.getParameter("error") != null) { %>
        <div class="alert alert-error"><%= request.getParameter("error") %></div>
    <% } %>
    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error"><%= request.getAttribute("error") %></div>
    <% } %>

    <div class="stats-bar">
        <span>Total employees: <strong><%= totalCount %></strong></span>
        <span>Page <%= currentPage %> of <%= totalPages %></span>
    </div>

    <div class="table-wrapper">
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>
                    <%
                        String nameOrder = "name".equalsIgnoreCase(sortBy) && "ASC".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
                        String nameIcon = "name".equalsIgnoreCase(sortBy) ? ("ASC".equalsIgnoreCase(sortOrder) ? " ^" : " v") : "";
                    %>
                    <a href="<%= request.getContextPath() %>/admin/dashboard?page=1&sortBy=name&sortOrder=<%= nameOrder %>">Name<%= nameIcon %></a>
                </th>
                <th>Email</th>
                <th>
                    <%
                        String deptOrder = "department".equalsIgnoreCase(sortBy) && "ASC".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
                        String deptIcon = "department".equalsIgnoreCase(sortBy) ? ("ASC".equalsIgnoreCase(sortOrder) ? " ^" : " v") : "";
                    %>
                    <a href="<%= request.getContextPath() %>/admin/dashboard?page=1&sortBy=department&sortOrder=<%= deptOrder %>">Department<%= deptIcon %></a>
                </th>
                <th>
                    <%
                        String salaryOrder = "salary".equalsIgnoreCase(sortBy) && "ASC".equalsIgnoreCase(sortOrder) ? "DESC" : "ASC";
                        String salaryIcon = "salary".equalsIgnoreCase(sortBy) ? ("ASC".equalsIgnoreCase(sortOrder) ? " ^" : " v") : "";
                    %>
                    <a href="<%= request.getContextPath() %>/admin/dashboard?page=1&sortBy=salary&sortOrder=<%= salaryOrder %>">Salary<%= salaryIcon %></a>
                </th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            <% if (employees == null || employees.isEmpty()) { %>
                <tr>
                    <td colspan="6" class="empty-state">No employees found.</td>
                </tr>
            <% } else {
                for (Employee emp : employees) { %>
                <tr>
                    <td><%= emp.getId() %></td>
                    <td><%= emp.getName() %></td>
                    <td><%= emp.getEmail() %></td>
                    <td><%= emp.getDepartment() %></td>
                    <td>$<%= String.format("%.2f", emp.getSalary()) %></td>
                    <td class="actions">
                        <a class="btn btn-small" href="<%= request.getContextPath() %>/admin/editEmployee?id=<%= emp.getId() %>">Edit</a>
                        <form action="<%= request.getContextPath() %>/admin/deleteEmployee" method="post" class="inline-form"
                              onsubmit="return confirm('Delete this employee?');">
                            <input type="hidden" name="id" value="<%= emp.getId() %>">
                            <button type="submit" class="btn btn-small btn-danger">Delete</button>
                        </form>
                    </td>
                </tr>
            <%  }
               } %>
            </tbody>
        </table>
    </div>

    <% if (totalPages > 1) { %>
    <nav class="pagination">
        <% if (currentPage > 1) { %>
            <a href="<%= request.getContextPath() %>/admin/dashboard?page=<%= currentPage - 1 %>&sortBy=<%= sortBy %>&sortOrder=<%= sortOrder %>">Previous</a>
        <% } %>
        <% for (int i = 1; i <= totalPages; i++) { %>
            <% if (i == currentPage) { %>
                <span class="active"><%= i %></span>
            <% } else { %>
                <a href="<%= request.getContextPath() %>/admin/dashboard?page=<%= i %>&sortBy=<%= sortBy %>&sortOrder=<%= sortOrder %>"><%= i %></a>
            <% } %>
        <% } %>
        <% if (currentPage < totalPages) { %>
            <a href="<%= request.getContextPath() %>/admin/dashboard?page=<%= currentPage + 1 %>&sortBy=<%= sortBy %>&sortOrder=<%= sortOrder %>">Next</a>
        <% } %>
    </nav>
    <% } %>
</main>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="java.util.List" %>
<%@ page import="com.aurionpro.model.User" %>
<!DOCTYPE html>

<html>
<head>
    <title>All Customers</title>
    <style>
        table { border-collapse: collapse; width: 80%; margin: 20px auto; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: center; }
        th { background-color: #f2f2f2; }
        .btn { padding: 5px 10px; text-decoration: none; margin: 0 5px; }
        .btn-edit { background-color: #4CAF50; color: white; }
        .btn-delete { background-color: #f44336; color: white; }
    </style>
</head>
<body>
    <h2 style="text-align:center;">Customer List</h2>
    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Username</th>
            <th>Role</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <%
            List<User> customers = (List<User>) request.getAttribute("customers");
            for (User user : customers) {
        %>
            <tr>
                <td><%= user.getId() %></td>
                <td><%= user.getFirstname() %> <%= user.getLastname() %></td>
                <td><%= user.getEmail() %></td>
                <td><%= user.getUsername() %></td>
                <td><%= user.getRole() %></td>
                <td>
                    <a class="btn btn-edit" href="edit-customer?id=<%= user.getId() %>">Edit</a>
                    <a class="btn btn-delete" href="delete-customer?id=<%= user.getId() %>"
                       onclick="return confirm('Are you sure you want to delete this customer?');">Delete</a>
                </td>
            </tr>
        <%
            }
        %>
        
         
        </tbody>
    </table>
    
     <br />
    <a href="${pageContext.request.contextPath}/admin/dashboard">Back to Dashboard</a>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ page import="com.aurionpro.model.User" %>
<%
    User customer = (User) request.getAttribute("customer");
    if (customer == null) {
%>
    <h2>Customer not found.</h2>
<%
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Customer</title>
</head>
<body>

<h2>Edit Customer</h2>

<form action="${pageContext.request.contextPath}/admin/edit-customer" method="post">
    <input type="hidden" name="id" value="<%= customer.getId() %>" />

    <label for="firstName">First Name:</label>
    <input type="text" name="firstName" value="<%= customer.getFirstname() %>" required><br><br>

    <label for="lastName">Last Name:</label>
    <input type="text" name="lastName" value="<%= customer.getLastname() %>" required><br><br>

    <label for="email">Email:</label>
    <input type="email" name="email" value="<%= customer.getEmail() %>" required><br><br>
    
     <label for="username">Username:</label>
    <input type="username" name="username" value="<%= customer.getUsername() %>" required><br><br>

    <input type="submit" value="Update Customer">
    <a href="${pageContext.request.contextPath}/admin/view-customers">Cancel</a>
</form>

</body>
</html>

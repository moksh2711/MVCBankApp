<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Add New User</title>
</head>
<body>
    <h2>Add New Customer</h2>
    
    <form action="${pageContext.request.contextPath}/admin/add-user" method="post">
        First Name: <input type="text" name="firstName" required /><br />
        Last Name: <input type="text" name="lastName" required /><br />
        Email: <input type="email" name="email" required /><br />
        Username: <input type="text" name="username" required /><br />
        Password: <input type="password" name="password" required /><br />
        <input type="hidden" name="role" value="customer" />
        <input type="submit" value="Create User" />
    </form>
    
    <c:if test="${not empty success}">
        <p style="color: green;">${success}</p>
    </c:if>
    
    <c:if test="${not empty error}">
        <p style="color: red;">${error}</p>
    </c:if>
    
    <br />
    <a href="${pageContext.request.contextPath}/admin/dashboard">Back to Dashboard</a>
</body>
</html>
    
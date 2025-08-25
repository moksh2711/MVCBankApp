<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Admin Dashboard</title>
<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f7f9fc;
        margin: 40px;
        color: #333;
    }

    h2 {
        color: #2c3e50;
        margin-bottom: 30px;
    }

    a {
        display: inline-block;
        text-decoration: none;
        background-color: #3498db;
        color: white;
        padding: 12px 25px;
        margin: 10px 15px 10px 0;
        border-radius: 5px;
        font-weight: bold;
        transition: background-color 0.3s ease;
    }

    a:hover {
        background-color: #2980b9;
    }
</style>
</head>
<body>
<h2>Admin Dashboard</h2>

<a href="${pageContext.request.contextPath}/admin/add-user">Add New Customer</a>
<a href="${pageContext.request.contextPath}/admin/view-customers">View All Customers</a>
<a href="${pageContext.request.contextPath}/admin/view-transactions">View All Transactions</a>

</body>
</html>

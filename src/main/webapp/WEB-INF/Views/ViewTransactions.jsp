<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.aurionpro.model.Transaction" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Transactions</title>
</head>
<body>
    <h2>All Transactions</h2>
    <a href="${pageContext.request.contextPath}/admin/dashboard">Back to DashBoard</a>

    <c:choose>
        <c:when test="${not empty transactions}">
            <table border="1" cellpadding="5" cellspacing="0">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Type</th>
                        <th>From User ID</th>
                        <th>To User ID</th>
                        <th>Amount</th>
                        <th>Date</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="txn" items="${transactions}">
                        <tr>
                            <td>${txn.id}</td>
                            <td>${txn.txnType}</td>
                            <td>${txn.fromUserId}</td>
                            <td>${txn.toUserId}</td>
                            <td>₹${txn.amount}</td>
                            <td>${txn.dateTime}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise>
            <p>No transactions available.</p>
        </c:otherwise>
    </c:choose>
</body>
</html>

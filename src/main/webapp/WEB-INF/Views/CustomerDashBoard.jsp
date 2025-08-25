<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.aurionpro.model.User" %>
<%@ page import="com.aurionpro.model.Transaction" %>
<%
    User customer = (User) session.getAttribute("user");
    Double balance = (Double) request.getAttribute("balance");
    List<Transaction> transactions = (List<Transaction>) request.getAttribute("transactions");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Customer Dashboard</title>
    <script>
        function toggleTransactions() {
            const section = document.getElementById("transactionSection");
            const btn = document.getElementById("toggleBtn");
            if (section.style.display === "none") {
                section.style.display = "block";
                btn.textContent = "Hide Transactions";
            } else {
                section.style.display = "none";
                btn.textContent = "View Transactions";
            }
        }
    </script>
</head>
<body>
    <h2>Welcome, <%= customer != null ? customer.getFirstname() + " " + customer.getLastname() : "Guest" %></h2>
    <p>Email: <%= customer != null ? customer.getEmail() : "" %></p>
    <p>Username: <%= customer != null ? customer.getUsername() : "" %></p>
    <h3>Current Balance: ₹<%= balance != null ? balance : "0.00" %></h3>

    <a href="<%= request.getContextPath() %>/customer/transaction-form">Make Transaction</a> |
    <a href="${pageContext.request.contextPath}/auth/logout">Logout</a>
    

    
    <br><br>
    <button id="toggleBtn" onclick="toggleTransactions()">View Transactions</button>

    
    <div id="transactionSection" style="display: none; margin-top: 20px;">
        <h3>Transaction History</h3>
        <table border="1">
            <tr><th>ID</th><th>Type</th><th>From</th><th>To</th><th>Amount</th><th>Date</th></tr>
            <%
                if (transactions != null && !transactions.isEmpty()) {
                    for (Transaction txn : transactions) {
            %>
                <tr>
                    <td><%= txn.getId() %></td>
                    <td><%= txn.getTxnType() %></td>
                    <td><%= txn.getFromUserId() %></td>
                    <td><%= txn.getToUserId() %></td>
                    <td>₹<%= txn.getAmount() %></td>
                    <td><%= txn.getDateTime() %></td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr><td colspan="6">No transactions available.</td></tr>
            <%
                }
            %>
        </table>
    </div>
</body>
</html>

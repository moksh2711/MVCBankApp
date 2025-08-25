<%@ page import="com.aurionpro.model.User" %>
<%
    User customer = (User) session.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head><title>Transaction</title></head>
<body>
   <h2>Transaction</h2>
   <form action="<%=request.getContextPath()%>/customer/do-transaction" method="post">
       <select name="txnType">
           <option value="deposit">Deposit</option>
           <option value="withdraw">Withdraw</option>
           <option value="transfer">Transfer</option>
       </select><br>
       <input type="number" name="amount" required><br>
       Transfer To (User ID): <input type="number" name="toUserId"><br>
       <button type="submit">Submit</button>
   </form>
   <a href="<%=request.getContextPath()%>/customer/dashboard">Back</a>
</body>
</html>

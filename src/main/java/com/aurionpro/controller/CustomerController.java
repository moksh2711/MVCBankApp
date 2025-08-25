package com.aurionpro.controller;

import com.aurionpro.dao.TransactionDao;
import com.aurionpro.model.Transaction;
import com.aurionpro.model.User;

import jakarta.annotation.Resource;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import javax.sql.DataSource;
import java.io.IOException;
import java.util.List;

@WebServlet("/customer/*")
public class CustomerController extends HttpServlet {
    @Resource(name = "jdbc/bank-source")
    private DataSource dataSource;

    private TransactionDao transactionDao;

    @Override
    public void init() throws ServletException {
        transactionDao = new TransactionDao(dataSource);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User customer = (session == null) ? null : (User) session.getAttribute("user");

        if (customer == null || !"CUSTOMER".equalsIgnoreCase(customer.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String path = request.getPathInfo();

        
        if (path == null || path.equals("/")) {
            response.sendRedirect(request.getContextPath() + "/customer/dashboard");
            return;
        }

        
        switch (path) {
            case "/dashboard":
                showDashboard(request, response, customer);
                break;

            case "/transaction-form":
                showTransactionForm(request, response);
                break;

            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User customer = (session == null) ? null : (User) session.getAttribute("user");

        if (customer == null || !"CUSTOMER".equalsIgnoreCase(customer.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String path = request.getPathInfo();
        if ("/do-transaction".equals(path)) {
            handleTransaction(request, response, customer);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void showDashboard(HttpServletRequest request, HttpServletResponse response, User customer)
            throws ServletException, IOException {
        double balance = transactionDao.getBalance(customer.getId());
        List<Transaction> transactions = transactionDao.getTransactionsByUserId(customer.getId());

        
        System.out.println("User ID: " + customer.getId() + ", Transactions: " + transactions.size());

        request.setAttribute("balance", balance);
        request.setAttribute("transactions", transactions);

        request.getRequestDispatcher("/WEB-INF/Views/CustomerDashBoard.jsp").forward(request, response);
    }

    private void showTransactionForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/WEB-INF/Views/TransactionForm.jsp").forward(request, response);
    }

    private void handleTransaction(HttpServletRequest request, HttpServletResponse response, User customer)
            throws ServletException, IOException {
        String type = request.getParameter("txnType");
        double amount = Double.parseDouble(request.getParameter("amount"));
        boolean success = false;

        switch (type) {
            case "deposit":
                success = transactionDao.deposit(customer.getId(), amount);
                break;
            case "withdraw":
                success = transactionDao.withdraw(customer.getId(), amount);
                break;
            case "transfer":
                int toUserId = Integer.parseInt(request.getParameter("toUserId"));
                success = transactionDao.transfer(customer.getId(), toUserId, amount);
                break;
        }

        response.sendRedirect(request.getContextPath() + "/customer/dashboard");
    }
}

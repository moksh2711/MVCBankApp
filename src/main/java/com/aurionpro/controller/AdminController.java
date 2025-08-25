package com.aurionpro.controller;

import java.io.IOException;
import java.util.List;

import javax.sql.DataSource;

import com.aurionpro.dao.TransactionDao;
import com.aurionpro.dao.UserDao;
import com.aurionpro.model.Transaction;
import com.aurionpro.model.User;
import com.aurionpro.utils.PasswordUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/*")
public class AdminController extends HttpServlet {

    @Resource(name = "jdbc/bank-source")
    private DataSource dataSource;

    private UserDao userDAO;
    private TransactionDao transactionDao;
    

    @Override
    public void init() throws ServletException {
        userDAO = new UserDao(dataSource);
        transactionDao = new TransactionDao(dataSource);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();
        if (path == null || path.equals("/")) {
            response.sendRedirect("admin/view-customers");
            return;
        }

        switch (path) {
            case "/add-user":
                showAddUserForm(request, response);
                break;
            case "/view-customers":
                viewCustomers(request, response);
                break;
            case "/edit-customer":
                showEditCustomerForm(request, response);
                break;
            case "/delete-customer":
                deleteCustomer(request, response);
                break;
            case "/view-transactions":  
                viewTransactions(request, response);
                break;
            case "/dashboard":
                showDashboard(request, response);
                break;

            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();

        if (path == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        switch (path) {
            case "/add-user":
                addUser(request, response);
                break;
            case "/edit-customer":
                updateCustomer(request, response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void showAddUserForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/Views/AddUser.jsp");
        dispatcher.forward(request, response);
    }

    private void addUser(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        String hashedPassword = PasswordUtils.hashPassword(password);

        User user = new User();
        user.setFirstname(firstName);
        user.setLastname(lastName);
        user.setEmail(email);
        user.setUsername(username);
        user.setPassword(hashedPassword);
        user.setRole(role);

        boolean success = userDAO.addUser(user);

        if (success) {
            request.setAttribute("success", "User created successfully.");
        } else {
            request.setAttribute("error", "Error creating user. Username might already exist.");
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/Views/AddUser.jsp");
        dispatcher.forward(request, response);
    }
    


    private void viewCustomers(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<User> customers = userDAO.getAllCustomers();
        request.setAttribute("customers", customers);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/Views/ViewCustomers.jsp");
        dispatcher.forward(request, response);
        System.out.println("Customers in servlet: " + customers.size());

    }
    
    private void showEditCustomerForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        User customer = userDAO.getUserById(id);

        if (customer == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Customer not found");
            return;
        }

        request.setAttribute("customer", customer);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/Views/EditCustomer.jsp");
        dispatcher.forward(request, response);
    }
    
    private void deleteCustomer(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        userDAO.deleteUserById(id);

        response.sendRedirect(request.getContextPath() + "/admin/view-customers");
    }
    
    private void updateCustomer(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String email = request.getParameter("email");
        String username = request.getParameter("username");

        User user = userDAO.getUserById(id);
        if (user == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        user.setFirstname(firstName);
        user.setLastname(lastName);
        user.setEmail(email);
        user.setUsername(username);

        userDAO.updateUser(user);
        response.sendRedirect(request.getContextPath() + "/admin/view-customers");
    }
    
    private void viewTransactions(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Transaction> transactions = transactionDao.getAllTransactions();
        request.setAttribute("transactions", transactions);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/Views/ViewTransactions.jsp");
        dispatcher.forward(request, response);
        System.out.println("Total transactions fetched: " + transactions.size());
    }
    
    private void showDashboard(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/Views/AdminDashBoard.jsp");
        dispatcher.forward(request, response);
    }



    

}

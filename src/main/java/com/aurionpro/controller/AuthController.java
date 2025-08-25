package com.aurionpro.controller;

import com.aurionpro.dao.UserDao;
import com.aurionpro.model.User;
import com.aurionpro.utils.PasswordUtils;

import jakarta.annotation.Resource;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/auth/*")  
public class AuthController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Resource(name = "jdbc/bank-source")
    private DataSource dataSource;

    private UserDao userDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDao(dataSource);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();

        if (path == null || path.equals("/login")) {
            
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/Views/login.jsp");
            dispatcher.forward(request, response);
            return;
        }

        if (path.equals("/logout")) {
            
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            response.sendRedirect(request.getContextPath() + "/auth/login");
            return;
        }

        response.sendError(HttpServletResponse.SC_NOT_FOUND);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getPathInfo();

        if (path == null || !path.equals("/login")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

       
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (password != null) {
            password = password.trim();
        }

        String hashedPassword = PasswordUtils.hashPassword(password);
        User user = userDAO.getUserByUsernameAndPassword(username, hashedPassword);

        if (user != null) {
            HttpSession session = request.getSession(true);
            session.setAttribute("user", user);

            if ("admin".equalsIgnoreCase(user.getRole())) {
                
                RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/Views/AdminDashBoard.jsp");
                dispatcher.forward(request, response);
            } else if ("customer".equalsIgnoreCase(user.getRole())) {
                
                response.sendRedirect(request.getContextPath() + "/customer/dashboard");
            } else {
                session.invalidate();
                request.setAttribute("error", "User role is invalid.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/Views/login.jsp");
                dispatcher.forward(request, response);
            }
        } else {
            
            request.setAttribute("error", "Invalid username or password.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/Views/login.jsp");
            dispatcher.forward(request, response);
        }
    }
}

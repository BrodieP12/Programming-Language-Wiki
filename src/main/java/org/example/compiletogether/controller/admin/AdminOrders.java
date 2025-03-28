package org.example.compiletogether.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.compiletogether.model.Order;
import org.example.compiletogether.data_access.OrderDAO;
import org.example.compiletogether.model.User;

import java.io.IOException;
import java.util.List;

@WebServlet(value="/orders")
public class AdminOrders extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User userFromSession = (User)session.getAttribute("activeUser");
        if(userFromSession == null || !userFromSession.getStatus().equals("active") || !userFromSession.getPrivileges().equals("admin")) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        List<Order> orders = OrderDAO.getOrdersAdmin();
        req.setAttribute("orders", orders);
        req.getRequestDispatcher("WEB-INF/ecommerce/admin-orders.jsp").forward(req, resp);
    }
}
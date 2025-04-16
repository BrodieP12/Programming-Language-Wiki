package org.example.compiletogether.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.compiletogether.data_access.VendorDAO;
import org.example.compiletogether.model.User;
import org.example.compiletogether.model.Vendor;

import java.io.IOException;
import java.util.List;

@WebServlet(value="/details")
public class ProgrammingLanguageDetails extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User userFromSession = (User)session.getAttribute("activeUser");
        if(userFromSession == null || !userFromSession.getStatus().equals("active") || !userFromSession.getPrivileges().equals("admin")) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        List<Vendor> vendors = VendorDAO.getVendorsAdmin();
        for(Vendor vendor : vendors) {
            System.out.println(vendor.toString());
        }
        req.setAttribute("vendors", vendors);
        req.getRequestDispatcher("WEB-INF/ecommerce/admin-vendors.jsp").forward(req, resp);
    }
}
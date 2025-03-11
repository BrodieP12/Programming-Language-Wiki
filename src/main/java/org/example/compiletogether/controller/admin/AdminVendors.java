package org.example.compiletogether.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.compiletogether.model.Vendor;
import org.example.compiletogether.data_access.VendorDAO;

import java.io.IOException;
import java.util.List;

@WebServlet(value="/vendors")
public class AdminVendors extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Vendor> vendors = VendorDAO.getVendorsAdmin();
        for(Vendor vendor : vendors) {
            System.out.println(vendor.toString());
        }
        req.setAttribute("vendors", vendors);
        req.getRequestDispatcher("WEB-INF/ecommerce/admin-vendors.jsp").forward(req, resp);
    }
}
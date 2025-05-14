package org.example.compiletogether.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.compiletogether.data_access.DoctorDAO;
import org.example.compiletogether.model.Doctor;
import org.example.shared.TestForAdmin;

import java.io.IOException;
import java.util.List;

@WebServlet("/doctor-list")
public class AdminDoctor extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if(!TestForAdmin.hasAdminRights(req, resp)) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        List<Doctor> doctors = DoctorDAO.getDoctorsAdmin();
        req.setAttribute("doctors", doctors);
        req.setAttribute("pageTitle", "All Doctors");
        req.getRequestDispatcher("WEB-INF/admin-doctors.jsp").forward(req, resp);
    }
}

package org.example.compiletogether.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.compiletogether.data_access.DoctorDAO;
import org.example.compiletogether.model.Doctor;
import org.example.compiletogether.model.Specialty;
import org.example.shared.TestForAdmin;

import java.io.IOException;
import java.util.List;

@WebServlet("/add-doctor")
public class AdminAddDoctor extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if(!TestForAdmin.hasAdminRights(req, resp)) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        List<Specialty> specialtyList = DoctorDAO.getSpecialties();
        req.setAttribute("specialties", specialtyList);
        req.getRequestDispatcher("WEB-INF/admin-add-doctor.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if(!TestForAdmin.hasAdminRights(req, resp)) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        req.setAttribute("firstName", firstName);
        req.setAttribute("lastName", lastName);
        List<Specialty> specialtyList = DoctorDAO.getSpecialties();
        req.setAttribute("specialties", specialtyList);

        boolean validationError = false;



        String[] specialtyArr = req.getParameterValues("specialties");
        String specialties = "";
        if(specialtyArr == null || specialtyArr.length == 0) {
            validationError = true;
            req.setAttribute("doctorAdded", false);
            req.setAttribute("specialtyError", true);
            req.setAttribute("doctorAddedMessage", "You must choose at least one specialty.");
        }
        if (specialtyArr != null && specialtyArr.length > 0) {
            specialties = "[" + String.join(",", specialtyArr) + "]";
        }
        req.setAttribute("specialtyArr", specialtyArr);

        Doctor doctor = new Doctor();
        if(DoctorDAO.countDoctorsWithFirstLastName(firstName, lastName)){
            req.setAttribute("doctorAdded", false);
            req.setAttribute("doctorAddedMessage", "A Doctor with this First and Last Name already exists");
            req.getRequestDispatcher("WEB-INF/admin-add-doctor.jsp").forward(req, resp);
            return;
        }
        try {
            doctor.setFirstName(firstName);
            req.setAttribute("firstNameError", false);
            req.setAttribute("firstNameMessage", "Looks good!");
        } catch (IllegalArgumentException e) {
            validationError = true;
            req.setAttribute("lastNameError", true);
            req.setAttribute("lastNameMessage", e.getMessage());
        }

        try {
            doctor.setLastName(lastName);
            req.setAttribute("lastNameError", false);
            req.setAttribute("lastNameMessage", "Looks good!");
        } catch(IllegalArgumentException e) {
            validationError = true;
            req.setAttribute("lastNameError", true);
            req.setAttribute("lastNameMessage", e.getMessage());
        }



        if(!validationError) {
            boolean doctorAdded = DoctorDAO.addDoctorWithSpecialties(doctor, specialties);
            req.setAttribute("doctorAdded", doctorAdded);
            if(doctorAdded) {
                req.setAttribute("doctorAddedMessage", "Successfully added Doctor!");
                resp.sendRedirect(resp.encodeRedirectURL(req.getContextPath() + "/doctor-list"));
            } else {
                req.setAttribute("doctorAddedMessage", "Failed to add Doctor!");
                req.getRequestDispatcher("WEB-INF/admin-add-doctor.jsp").forward(req, resp);
            }
        }

        resp.sendRedirect(resp.encodeRedirectURL(req.getContextPath() + "/doctor-list"));
    }
}

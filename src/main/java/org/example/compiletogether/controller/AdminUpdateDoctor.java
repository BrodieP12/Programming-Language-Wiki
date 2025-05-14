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

@WebServlet("/update-doctor")
public class AdminUpdateDoctor extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if(!TestForAdmin.hasAdminRights(req, resp)) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }

        String id = req.getParameter("id");
        req.setAttribute("id", id);
        Doctor doctor = DoctorDAO.getDoctorByID(Integer.parseInt(id));

        List<Specialty> specialtyList = DoctorDAO.getSpecialties();
        req.setAttribute("specialties", specialtyList);

        String[] specialtyArr = doctor.getSpecialtyIds();
        req.setAttribute("specialtyArr", specialtyArr);

        req.setAttribute("doctor", doctor);
        req.getRequestDispatcher("WEB-INF/admin-update-doctor.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if(!TestForAdmin.hasAdminRights(req, resp)) {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        String firstName = req.getParameter("firstName");
        String lastName = req.getParameter("lastName");
        String id = req.getParameter("id");
        req.setAttribute("firstName", firstName);
        req.setAttribute("lastName", lastName);
        req.setAttribute("id", id);
        List<Specialty> specialtyList = DoctorDAO.getSpecialties();
        req.setAttribute("specialties", specialtyList);


        boolean validationError = false;


        String[] specialtyArr = req.getParameterValues("specialties");
        String specialties = "";
        if(specialtyArr == null || specialtyArr.length == 0) {
            validationError = true;
            req.setAttribute("doctorUpdated", false);
            req.setAttribute("specialtyError", true);
            req.setAttribute("doctorUpdatedMessage", "You must choose at least one specialty.");
        }
        if (specialtyArr != null && specialtyArr.length > 0) {
            specialties = "[" + String.join(",", specialtyArr) + "]";
        }
        req.setAttribute("specialtyArr", specialtyArr);

        Doctor newDoctor = new Doctor();
        try {
            newDoctor.setFirstName(firstName);
            req.setAttribute("firstNameError", false);
            req.setAttribute("firstNameMessage", "Looks good!");
        } catch (IllegalArgumentException e) {
            validationError = true;
            req.setAttribute("lastNameError", true);
            req.setAttribute("lastNameMessage", e.getMessage());
        }

        try {
            newDoctor.setLastName(lastName);
            req.setAttribute("lastNameError", false);
            req.setAttribute("lastNameMessage", "Looks good!");
        } catch(IllegalArgumentException e) {
            validationError = true;
            req.setAttribute("lastNameError", true);
            req.setAttribute("lastNameMessage", e.getMessage());
        }

        Doctor oldDoctor = DoctorDAO.getDoctorByID(Integer.parseInt(id));
        req.setAttribute("doctor", oldDoctor);
        if(!validationError) {

            boolean doctorAdded = DoctorDAO.updateDoctor(Integer.parseInt(id), oldDoctor, newDoctor, specialties);
            req.setAttribute("doctorUpdated", doctorAdded);
            if(doctorAdded) {
                req.setAttribute("doctorUpdatedMessage", "Successfully added Doctor!");
            } else {
                req.setAttribute("doctorUpdatedMessage", "Failed to add Doctor!");
            }
        }
        req.getRequestDispatcher("WEB-INF/admin-update-doctor.jsp").forward(req, resp);
    }
}

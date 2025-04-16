package org.example.compiletogether.controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.compiletogether.data_access.ProgrammingLanguageDAO;
import org.example.compiletogether.model.User;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("")
public class HomeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User)session.getAttribute("activeUser");
        req.setAttribute("user", user);
        List<ProgrammingLanguage> langs = ProgrammingLanguageDAO.retrieveProgrammingLanguagesFromDB();
        List<ProgrammingLanguage> displayable = new ArrayList<>();
        for(ProgrammingLanguage lang : langs) {
            if(lang.isDisplayedOnHomepage() == true){
                displayable.add(lang);
            }
        }
        req.setAttribute("displayable", displayable);
        req.setAttribute("pageTitle", "Home");
        req.getRequestDispatcher("/WEB-INF/home.jsp").forward(req, resp);
    }
}


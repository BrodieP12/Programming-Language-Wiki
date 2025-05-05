package org.example.compiletogether.controller;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.compiletogether.data_access.ProgrammingLanguageDAO;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;

import java.io.IOException;
import java.util.List;

@WebServlet("/list")
public class ProgrammingLanguageList extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<ProgrammingLanguage> programmingLanguages = ProgrammingLanguageDAO.retrieveProgrammingLanguagesFromDB();


        req.setAttribute("programmingLanguages", programmingLanguages);
        req.getRequestDispatcher("WEB-INF/list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<ProgrammingLanguage> programmingLanguages = ProgrammingLanguageDAO.retrieveProgrammingLanguagesFromDB();


        req.setAttribute("programmingLanguages", programmingLanguages);
        req.getRequestDispatcher("WEB-INF/list.jsp").forward(req, resp);
    }
}

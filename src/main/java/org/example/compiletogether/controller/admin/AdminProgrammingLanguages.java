package org.example.compiletogether.controller.admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.compiletogether.data_access.ProgrammingLanguageDAO;
import org.example.compiletogether.data_access.UserDAO;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;
import org.example.compiletogether.model.User;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin-programming-language-list")
public class AdminProgrammingLanguages extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User userFromSession = (User)session.getAttribute("activeUser");
        if(userFromSession == null || !userFromSession.getStatus().equals("active") || !userFromSession.getPrivileges().contains("admin")) {
            session.setAttribute("flashMessageWarning", "You do not have permission to access this page");
            resp.sendRedirect("login");
            return;
        }

        List<ProgrammingLanguage> programmingLanguages = ProgrammingLanguageDAO.retrieveProgrammingLanguagesFromDB();
        req.setAttribute("languages", programmingLanguages);
        req.setAttribute("pageTitle", "All Programming Languages");
        req.getRequestDispatcher("WEB-INF/admin-programming-languages.jsp").forward(req, resp);
    }
}

package org.example.compiletogether.controller;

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

@WebServlet("/delete-programming-language")
public class DeleteProgrammingLanguage extends HttpServlet{
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User)session.getAttribute("activeUser");
        String id = req.getParameter("language_id");
        String name = req.getParameter("confirmLangName");
        req.setAttribute("language_id", id);
        req.setAttribute("confirmLangName", name);

        if(user == null || !user.getPrivileges().contains("admin")) {
            session.setAttribute("flashMessageWarning", "You must have admin privileges to delete programming languages.");
            ProgrammingLanguage programmingLanguage = ProgrammingLanguageDAO.retrieveProgrammingLanguageFromDBbyID(Integer.parseInt(id));
            req.setAttribute("language", programmingLanguage);
            req.getRequestDispatcher("WEB-INF/edit-programming-language.jsp").forward(req, resp);
        }

        boolean errorFound = false;
        if(!ProgrammingLanguageDAO.countLanguagesWithNameAndID(Integer.parseInt(id), name)) {
            errorFound = true;
            session.setAttribute("flashMessageWarning", "You entered the wrong Programming language name.");
        }

        if(!errorFound) {
            boolean deleted = ProgrammingLanguageDAO.deleteProgrammingLanguage(Integer.parseInt(id));
            if(deleted) {
                session.setAttribute("flashMessageWarning", name + " has been deleted.");
                resp.sendRedirect(resp.encodeRedirectURL(req.getContextPath() + "/list"));
                return;
            }
        }
        if(errorFound) {
            session.setAttribute("flashMessageWarning", "Uh Oh! It appears that there was an error!");
            ProgrammingLanguage programmingLanguage = ProgrammingLanguageDAO.retrieveProgrammingLanguageFromDBbyID(Integer.parseInt(id));
            req.setAttribute("language", programmingLanguage);
            req.getRequestDispatcher("WEB-INF/edit-programming-language.jsp").forward(req, resp);
        }
    }
}

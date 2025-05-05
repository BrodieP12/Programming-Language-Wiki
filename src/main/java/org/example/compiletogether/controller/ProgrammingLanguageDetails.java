package org.example.compiletogether.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.compiletogether.data_access.ProgrammingLanguageDAO;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;
import org.example.compiletogether.model.User;

import java.io.IOException;

@WebServlet(value="/language-details")
public class ProgrammingLanguageDetails extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Get the language_id parameter from the request
        String languageIdStr = req.getParameter("language_id");
        if (languageIdStr == null || languageIdStr.isEmpty()) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing language_id parameter");
            return;
        }
        
        try {
            int languageId = Integer.parseInt(languageIdStr);
            
            // Retrieve the programming language with all its details
            ProgrammingLanguage language = ProgrammingLanguageDAO.retrieveProgrammingLanguageFromDBbyID(languageId);
            
            if (language == null) {
                resp.sendError(HttpServletResponse.SC_NOT_FOUND, "Programming language not found");
                return;
            }
            
            // Set the language as a request attribute
            req.setAttribute("language", language);
            
            // Forward to the details.jsp page
            req.getRequestDispatcher("WEB-INF/details.jsp").forward(req, resp);
            
        } catch (NumberFormatException e) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid language_id parameter");
        } catch (Exception e) {
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error retrieving programming language details");
            e.printStackTrace();
        }
    }
}
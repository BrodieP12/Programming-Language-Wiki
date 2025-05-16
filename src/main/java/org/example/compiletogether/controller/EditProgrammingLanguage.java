package org.example.compiletogether.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.compiletogether.data_access.ProgrammingLanguageDAO;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;
import org.example.shared.TestForAdmin;

import java.io.IOException;
import java.util.List;

@WebServlet("/edit-programming-language")
public class EditProgrammingLanguage extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        if(!TestForAdmin.hasAdminRights(req, resp)) {
            session.setAttribute("flashMessageWarning", "You do not have permission to access this page");
            resp.sendRedirect("login");
            return;
        }
        String id = req.getParameter("language_id");
        req.setAttribute("language_id", id);
        ProgrammingLanguage programmingLanguage = ProgrammingLanguageDAO.retrieveProgrammingLanguageFromDBbyID(Integer.parseInt(id));

        req.setAttribute("language", programmingLanguage);
        req.getRequestDispatcher("WEB-INF/edit-programming-language.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        if(!TestForAdmin.hasAdminRights(req, resp)) {
            session.setAttribute("flashMessageWarning", "You do not have permission to access this page");
            resp.sendRedirect("login");
            return;
        }
        String languageName = req.getParameter("languageName");
        String version = req.getParameter("version");
        String iconURL = req.getParameter("iconURL");
        String description = req.getParameter("description");
        String wikipediaURL = req.getParameter("wikipediaURL");
        String homepageURL = req.getParameter("homepageURL");
        String githubRepoURL = req.getParameter("githubRepoURL");
        String[] availableForCompiler = req.getParameterValues("availableForCompiler");
        String createdYear = req.getParameter("createdYear");
        String wikidataURL = req.getParameter("wikidataURL");
        String stackoverflowURL = req.getParameter("stackoverflowURL");
        String quoraURL = req.getParameter("quoraURL");
        String redditURL = req.getParameter("redditURL");
        String id = req.getParameter("language_id");
        req.setAttribute("languageName", languageName);
        req.setAttribute("version", version);
        req.setAttribute("iconURL", iconURL);
        req.setAttribute("description", description);
        req.setAttribute("wikipediaURL", wikipediaURL);
        req.setAttribute("homepageURL", homepageURL);
        req.setAttribute("githubRepoURL", githubRepoURL);
        req.setAttribute("availableForCompiler", (availableForCompiler != null && availableForCompiler[0].equals("compilerCompatible")) ? "true" : "");
        req.setAttribute("createdYear", createdYear);
        req.setAttribute("wikidataURL", wikidataURL);
        req.setAttribute("stackoverflowURL", stackoverflowURL);
        req.setAttribute("quoraURL", quoraURL);
        req.setAttribute("redditURL", redditURL);
        req.setAttribute("language_id", id);


        boolean validationError = false;
        ProgrammingLanguage newProgrammingLanguage = new ProgrammingLanguage();

        if(trySetProperty(req, "languageName", languageName, newProgrammingLanguage::setLanguageName)){
            validationError = true;
        }
        //version
        newProgrammingLanguage.setVersion(version);
        //icon
        if(trySetProperty(req, "iconURL", iconURL, newProgrammingLanguage::setIcon)){
            validationError = true;
        }
        // description
        if(trySetProperty(req, "description", description, newProgrammingLanguage::setDescription)){
            validationError = true;
        }
        // wikipediaURL
        if(trySetProperty(req, "wikipediaURL", wikipediaURL, newProgrammingLanguage::setWikipediaUrl)){
            validationError = true;
        }
        // homepageURL
        if(trySetProperty(req, "homepageURL", homepageURL, newProgrammingLanguage::setHomepageUrl)){
            validationError = true;
        }
        // githubURL
        if(trySetProperty(req, "githubRepoURL", githubRepoURL, newProgrammingLanguage::setGithubRepoUrl)){
            validationError = true;
        }
        // availableForCompiler
        newProgrammingLanguage.setAvailableForCompiler((availableForCompiler != null && availableForCompiler[0].equals("compilerCompatible")) ? true : false);
        // createdYear
        int createdYearInt = 0;
        if(!createdYear.isEmpty() && createdYear != null){
            try{
                createdYearInt = Integer.parseInt(createdYear);
            } catch (NumberFormatException e){
                req.setAttribute("createdYearError", true);
                req.setAttribute("createdYearMessage", "Please enter a valid year");
                validationError = true;
            }
        }

        if(trySetProperty(req, "createdYear", createdYearInt, newProgrammingLanguage::setCreatedYear)){
            validationError = true;
        }
        // wikidataURL
        if(trySetProperty(req, "wikidataURL", wikidataURL, newProgrammingLanguage::setWikidataUrl)){
            validationError = true;
        }
        // stackoverflowURL
        if(trySetProperty(req, "stackoverflowURL", stackoverflowURL, newProgrammingLanguage::setStackoverflowUrl)){
            validationError = true;
        }
        // quoraURL
        if(trySetProperty(req, "quoraURL", stackoverflowURL, newProgrammingLanguage::setQuoraUrl)){
            validationError = true;
        }
        // redditURL
        if(trySetProperty(req, "redditURL", redditURL, newProgrammingLanguage::setRedditUrl)){
            validationError = true;
        }

        req.setAttribute("language", newProgrammingLanguage);
       if(!validationError) {
            boolean programmingLanguageAdded = ProgrammingLanguageDAO.editProgrammingLanguage(Integer.parseInt(id), newProgrammingLanguage);
            req.setAttribute("programmingLanguageUpdated", programmingLanguageAdded);
            if(programmingLanguageAdded) {
                req.setAttribute("programmingLanguageUpdatedMessage", "Successfully updated Programming Language!");
            } else {
                req.setAttribute("programmingLanguageUpdatedMessage", "Failed to update Programming Language!");
            }
        }
        req.getRequestDispatcher("WEB-INF/edit-programming-language.jsp").forward(req, resp);
    }
    // The following code is from ChatGPT
    @FunctionalInterface
    interface ValidatingSetter<T> {
        void apply(T value) throws IllegalArgumentException;
    }

    private <T> boolean trySetProperty(HttpServletRequest req,
                                       String attributeBaseName,
                                       T value,
                                       AddProgrammingLanguage.ValidatingSetter<T> setterAction) {
        try {
            setterAction.apply(value); // Execute the specific setter logic
            req.setAttribute(attributeBaseName + "Error", false);
            req.setAttribute(attributeBaseName + "Message", "Looks good!");
            return false; // No error occurred
        } catch (IllegalArgumentException e) {
            req.setAttribute(attributeBaseName + "Error", true);
            req.setAttribute(attributeBaseName + "Message", e.getMessage());
            return true; // Validation error occurred
        }
    }
}

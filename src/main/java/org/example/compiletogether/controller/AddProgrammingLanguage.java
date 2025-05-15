package org.example.compiletogether.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.compiletogether.data_access.DoctorDAO;
import org.example.compiletogether.data_access.ProgrammingLanguageDAO;
import org.example.compiletogether.model.Doctor;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;

import java.io.IOException;

@WebServlet("/add-programming-language")
public class AddProgrammingLanguage extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("WEB-INF/add-programming-language.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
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

        boolean validationError = false;
        ProgrammingLanguage pl = new ProgrammingLanguage();

        // language
        if(trySetProperty(req, "languageName", languageName, pl::setLanguageName)){
            validationError = true;
        }
        //version
        pl.setVersion(version);
        //icon
        if(trySetProperty(req, "iconURL", iconURL, pl::setIcon)){
            validationError = true;
        }
        // description
        if(trySetProperty(req, "description", description, pl::setDescription)){
            validationError = true;
        }
        // wikipediaURL
        if(trySetProperty(req, "wikipediaURL", wikipediaURL, pl::setWikipediaUrl)){
            validationError = true;
        }
        // homepageURL
        if(trySetProperty(req, "homepageURL", homepageURL, pl::setHomepageUrl)){
            validationError = true;
        }
        // githubURL
        if(trySetProperty(req, "githubRepoURL", githubRepoURL, pl::setGithubRepoUrl)){
            validationError = true;
        }
        // availableForCompiler
        pl.setAvailableForCompiler((availableForCompiler != null && availableForCompiler[0].equals("compilerCompatible")) ? true : false);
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

        if(trySetProperty(req, "createdYear", createdYearInt, pl::setCreatedYear)){
            validationError = true;
        }
        // wikidataURL
        if(trySetProperty(req, "wikidataURL", wikidataURL, pl::setWikidataUrl)){
            validationError = true;
        }
        // stackoverflowURL
        if(trySetProperty(req, "stackoverflowURL", stackoverflowURL, pl::setStackoverflowUrl)){
            validationError = true;
        }
        // quoraURL
        if(trySetProperty(req, "quoraURL", stackoverflowURL, pl::setQuoraUrl)){
            validationError = true;
        }
        // redditURL
        if(trySetProperty(req, "redditURL", redditURL, pl::setRedditUrl)){
            validationError = true;
        }

        if(!validationError) {
            boolean programmingLanguageAdded = ProgrammingLanguageDAO.addProgrammingLanguage(pl);
            req.setAttribute("programmingLanguageAdded", programmingLanguageAdded);
            if(programmingLanguageAdded) {
                req.setAttribute("programmingLanguageAddedMessage", "Successfully added Programming Language!");
            } else {
                req.setAttribute("programmingLanguageAddedMessage", "Failed to add Programming Language!");
                req.getRequestDispatcher("WEB-INF/add-programming-language.jsp").forward(req, resp);
            }
        }

        req.getRequestDispatcher("WEB-INF/add-programming-language.jsp").forward(req, resp);
    }

    // The following code is from ChatGPT
    @FunctionalInterface
    interface ValidatingSetter<T> {
        void apply(T value) throws IllegalArgumentException;
    }

    private <T> boolean trySetProperty(HttpServletRequest req,
                                       String attributeBaseName,
                                       T value,
                                       ValidatingSetter<T> setterAction) {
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

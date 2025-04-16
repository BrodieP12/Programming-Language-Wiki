package org.example.compiletogether.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import org.example.compiletogether.data_access.ProgrammingLanguageDAO;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;
import org.example.shared.Config;

import java.io.IOException;
import java.io.InputStream;
import java.time.Instant;

@WebServlet("/uploadSVG")
@MultipartConfig(maxFileSize = 1024 * 1024 * 2) // 2MB max
public class UploadSVGServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("pageTitle", "Sign up for an account");
        //req.setAttribute("google_recaptcha_token", Config.getEnv("GOOGLE_RECAPTCHA_SITE_KEY"));
        req.getRequestDispatcher("/WEB-INF/add-programming-language.jsp").forward(req, resp);
    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            request.setCharacterEncoding("UTF-8");

            // Get file part
            Part svgPart = request.getPart("svgFile");
            InputStream svgStream = svgPart.getInputStream();

            // Get all form fields
            String language = request.getParameter("language");
            String displayName = request.getParameter("displayName");
            String version = request.getParameter("version");
            boolean premium = request.getParameter("premium") != null;
            String description = request.getParameter("description");
            String wikipediaUrl = request.getParameter("wikipediaUrl");
            String homepageUrl = request.getParameter("homepageUrl");
            String githubUrl = request.getParameter("githubUrl");
            boolean availableForCompiler = request.getParameter("availableForCompiler") != null;
            int createdYear = Integer.parseInt(request.getParameter("createdYear"));
            boolean displayedOnHomepage = request.getParameter("displayedOnHomepage") != null;
            String wikidataUrl = request.getParameter("wikidataUrl");
            String stackoverflowUrl = request.getParameter("stackoverflowUrl");
            String quoraUrl = request.getParameter("quoraUrl");
            String redditUrl = request.getParameter("redditUrl");

            // Create object
            ProgrammingLanguage lang = new ProgrammingLanguage(
                    0, // languageId (assume auto-increment)
                    language,
                    version,
                    premium,
                    Instant.now(),
                    null, // iconData (can be null unless used separately)
                    description,
                    wikipediaUrl,
                    homepageUrl,
                    githubUrl,
                    availableForCompiler,
                    createdYear,
                    displayedOnHomepage,
                    wikidataUrl,
                    stackoverflowUrl,
                    quoraUrl,
                    redditUrl,
                    displayName
            );

            // 👇 store the SVG stream inside the object
            lang.setSvgInputStream(svgStream);

            // Call the DAO method
            boolean success = ProgrammingLanguageDAO.addLanguagesToDB(lang);

            // Respond to client
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().println(success
                    ? "<p style='color:green;'>Programming Language added successfully!</p>"
                    : "<p style='color:red;'>Failed to add Programming Language.</p>");

        } catch (Exception e) {
            response.setContentType("text/html;charset=UTF-8");
            response.getWriter().println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
            e.printStackTrace();
        }
        request.getRequestDispatcher("/WEB-INF/add-programming-language.jsp").forward(request, response);
    }
}

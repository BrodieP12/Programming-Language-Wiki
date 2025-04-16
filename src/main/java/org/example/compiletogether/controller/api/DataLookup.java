package org.example.compiletogether.controller.api;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.compiletogether.data_access.LookupDAO;
import org.example.compiletogether.data_access.ProgrammingLanguageDAO;
import org.example.compiletogether.model.ProgrammingLanguageData.*;
import com.google.gson.GsonBuilder;


import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/api/lookup")
public class DataLookup extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String type = req.getParameter("type");
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        try (PrintWriter out = resp.getWriter()) {
            if ("designer".equalsIgnoreCase(type)) {
                List<Designer> designers = LookupDAO.getAllDesigners();
                out.write(new Gson().toJson(designers));
            } else if ("developer".equalsIgnoreCase(type)) {
                List<Developer> developers = LookupDAO.getAllDevelopers();
                out.write(new Gson().toJson(developers));
            } else if ("programmingLanguage".equalsIgnoreCase(type)) {
                List<ProgrammingLanguage> rawList = ProgrammingLanguageDAO.retrieveProgrammingLanguagesFromDB();

                List<ProgrammingLanguageDTO> safeList = rawList.stream()
                        .map(p -> new ProgrammingLanguageDTO(
                                p.getLanguageId(),
                                p.getLanguageName(),
                                p.getDisplayName(),
                                p.getVersion(),
                                p.isPremium(),
                                p.getLastUpdated().toString(),
                                p.getIconData(),
                                p.getDescription(),
                                p.getWikipediaUrl(),
                                p.getHomepageUrl(),
                                p.getGithubRepoUrl(),
                                p.isAvailableForCompiler(),
                                p.getCreatedYear(),
                                p.isDisplayedOnHomepage(),
                                p.getWikidataUrl(),
                                p.getStackoverflowUrl(),
                                p.getQuoraUrl(),
                                p.getRedditUrl()
                        ))
                        .toList();
                Gson gson = new GsonBuilder().disableHtmlEscaping().create();
                String json = gson.toJson(safeList);
                out.write(json);
            } else if ("languageTypes".equalsIgnoreCase(type)) {
                List<LanguageTypes> langtypes = LookupDAO.getAllLanguageTypes();
                out.write(new Gson().toJson(langtypes));
            } else {
                resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                out.write("{\"error\":\"Unknown lookup type.\"}");
            }
        }
    }
}

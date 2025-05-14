package org.example.compiletogether.controller;


import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.compiletogether.data_access.ProgrammingLanguageDAO;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;

import java.io.IOException;
import java.util.*;

@WebServlet("/list")
public class ProgrammingLanguageList extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String limitStr = req.getParameter("limit");
        String filterType = req.getParameter("filterType");
        String dynamicFilter = req.getParameter("dynamicFilter");
        req.setAttribute("filterType", filterType);
        req.setAttribute("dynamicFilter", dynamicFilter);
        int limit = 10;
        try {
            limit = Integer.parseInt(limitStr);
        } catch (NumberFormatException e) {
            if (limit < 0) {
                limit = 10;
            }
        }
        req.setAttribute("limit", limit);

        int totalLanguages = ProgrammingLanguageDAO.getProgrammingLanguageCount();

        if(filterType == null || filterType.trim().equalsIgnoreCase("")) {
            totalLanguages =  ProgrammingLanguageDAO.getProgrammingLanguageCount();
        } else if(filterType.trim().equalsIgnoreCase("best_used_for")) {
            String convertedString = convertSnakeToTitleCase(dynamicFilter);
            totalLanguages = ProgrammingLanguageDAO.countAllLanguagesByBestUsedFor(convertedString);
        } else if(filterType.trim().equalsIgnoreCase("types")) {
            String convertedString = convertSnakeToTitleCase(dynamicFilter);
            totalLanguages = ProgrammingLanguageDAO.countLanguagesForType(convertedString);
        } else if(filterType.trim().equalsIgnoreCase("paradigms")) {
            String convertedString = convertSnakeToTitleCase(dynamicFilter);
            totalLanguages = ProgrammingLanguageDAO.countLanguagesForParadigm(convertedString);
        }


        int totalPages = totalLanguages / limit;
        if(totalLanguages % limit != 0) {
            totalPages++;
        }
        req.setAttribute("totalPages", totalPages);
        req.setAttribute("totalLanguages", totalLanguages);

        Map<String, List<String>> categories = new HashMap<>();

        List<String> bestUsedForProjects = ProgrammingLanguageDAO.getAllBestUsedFor();
        categories.put("BestUsedForProjects", removeDuplicatesUsingHashSet(bestUsedForProjects));

        List<String> paradigms = ProgrammingLanguageDAO.getAllParadigms();
        categories.put("Paradigms", removeDuplicatesUsingHashSet(paradigms));

        List<String> types = ProgrammingLanguageDAO.getAllLanguageTypes();
        categories.put("LanguageTypes", removeDuplicatesUsingHashSet(types));

        Gson gson = new Gson();
        String categoriesJson = gson.toJson(categories);
        req.setAttribute("categories", categoriesJson);



        // Get the page number
        String pageStr = req.getParameter("page");
        int page = 1;
        try {
            page = Integer.parseInt(pageStr);
        } catch (NumberFormatException e) {

        }
        if(page > totalPages) {
            page = totalPages;
        } else if(page < 1) {
            page = 1;
        }
        req.setAttribute("page", page);
        int offset = (page - 1) * limit;


        // Calculate begin and end page links
        int pageLinks = 5;
        int beginPage = page / pageLinks * pageLinks > 0 ? page / pageLinks * pageLinks : 1;
        int endPage = beginPage + pageLinks - 1 > totalPages ? totalPages : beginPage + pageLinks - 1;
        req.setAttribute("beginPage", beginPage);
        req.setAttribute("endPage", endPage);

        // Determine first and last products shown
        int firstLanguageShown = 1 + (page - 1) * limit;
        req.setAttribute("firstLanguageShown", firstLanguageShown);

        int lastLanguageShown = limit + (page - 1) * limit;
        if(lastLanguageShown > totalLanguages) {
            lastLanguageShown = totalLanguages;
        }
        req.setAttribute("lastLanguageShown", lastLanguageShown);

        List<ProgrammingLanguage> programmingLanguages = ProgrammingLanguageDAO.retrieveProgrammingLanguagesFromDB();

        if(filterType == null || filterType.trim().equalsIgnoreCase("")) {
            programmingLanguages =  ProgrammingLanguageDAO.getLimitedProgrammingLanguages(limit, offset);
        } else if(filterType.trim().equalsIgnoreCase("best_used_for")) {
            String convertedString = convertSnakeToTitleCase(dynamicFilter);
            programmingLanguages = ProgrammingLanguageDAO.getAllLanguagesByBestUsedFor(limit, offset, convertedString);
        } else if(filterType.trim().equalsIgnoreCase("types")) {
            String convertedString = convertSnakeToTitleCase(dynamicFilter);
            programmingLanguages = ProgrammingLanguageDAO.getLanguagesForType(limit, offset, convertedString);
        } else if(filterType.trim().equalsIgnoreCase("paradigms")) {
            String convertedString = convertSnakeToTitleCase(dynamicFilter);
            programmingLanguages = ProgrammingLanguageDAO.getLanguagesForParadigm(limit, offset, convertedString);
        }

        req.setAttribute("programmingLanguages", programmingLanguages);
        req.getRequestDispatcher("WEB-INF/list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<ProgrammingLanguage> programmingLanguages = ProgrammingLanguageDAO.retrieveProgrammingLanguagesFromDB();



        req.setAttribute("programmingLanguages", programmingLanguages);
        req.getRequestDispatcher("WEB-INF/list.jsp").forward(req, resp);
    }

    public static List<String> removeDuplicatesUsingHashSet(List<String> listWithDuplicates) {
        if (listWithDuplicates == null) {
            return new ArrayList<>();
        }
        Set<String> setWithoutDuplicates = new HashSet<>(listWithDuplicates);
        return new ArrayList<>(setWithoutDuplicates);
    }

    public static String convertSnakeToTitleCase(String snakeCaseString) {
        if (snakeCaseString == null || snakeCaseString.isEmpty()) {
            return "";
        }

        String[] words = snakeCaseString.split("_");
        StringBuilder titleCaseBuilder = new StringBuilder();

        for (String word : words) {
            if (word.isEmpty()) {
                continue; // Skip empty parts if there are multiple underscores together
            }
            // Capitalize the first letter and append the rest of the word
            titleCaseBuilder.append(Character.toUpperCase(word.charAt(0)))
                    .append(word.substring(1).toLowerCase());
            titleCaseBuilder.append(" "); // Add a space between words
        }

        // Remove the trailing space if there is one
        if (titleCaseBuilder.length() > 0) {
            return titleCaseBuilder.toString().trim();
        } else {
            return ""; // Should not happen if input validation is correct, but as a safeguard
        }
    }
}

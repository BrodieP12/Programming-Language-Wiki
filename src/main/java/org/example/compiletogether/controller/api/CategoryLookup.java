package org.example.compiletogether.controller.api;

import com.google.gson.Gson;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.compiletogether.data_access.ProgrammingLanguageDAO;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@WebServlet("/category-lookup")
public class CategoryLookup extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        List<String> bestUsedForProjects = ProgrammingLanguageDAO.getAllBestUsedFor();
        req.setAttribute("bestUsedForProjects",removeDuplicatesUsingHashSet(bestUsedForProjects));

        String jsonStringList = new Gson().toJson(bestUsedForProjects);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        // 4. Write the JSON string to the response
        PrintWriter out = resp.getWriter();
        out.print(jsonStringList);
        out.flush();
    }
    public static List<String> removeDuplicatesUsingHashSet(List<String> listWithDuplicates) {
        if (listWithDuplicates == null) {
            return new ArrayList<>();
        }
        Set<String> setWithoutDuplicates = new HashSet<>(listWithDuplicates);
        return new ArrayList<>(setWithoutDuplicates);
    }
}

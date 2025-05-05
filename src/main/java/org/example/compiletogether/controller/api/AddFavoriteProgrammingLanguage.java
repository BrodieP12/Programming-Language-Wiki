package org.example.compiletogether.controller.api;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.compiletogether.data_access.ProgrammingLanguageDAO;
import org.example.compiletogether.data_access.UserDAO;
import org.example.compiletogether.model.ProgrammingLanguageData.FavoriteProgrammingLanguageWeb;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;
import org.example.compiletogether.model.User;

import java.io.IOException;

@WebServlet("/api/add-favorite-programming-language")
public class AddFavoriteProgrammingLanguage extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        int programmingLanguageId = Integer.parseInt(req.getParameter("prog_lang_id"));

        ProgrammingLanguage language = ProgrammingLanguageDAO.retrieveProgrammingLanguageFromDBbyID(programmingLanguageId);
        if (language == null) {
            return;
        }

        HttpSession session = req.getSession();
        FavoriteProgrammingLanguageWeb favoriteProgrammingLanguageList = (FavoriteProgrammingLanguageWeb) session.getAttribute("favoriteProgrammingLanguage");
        if (favoriteProgrammingLanguageList == null) {
            favoriteProgrammingLanguageList = new FavoriteProgrammingLanguageWeb();
        }

        User user = (User)session.getAttribute("activeUser");
        if(user == null){
            System.out.println("User not logged in");
        }


        if("add".equals(action)) {
            favoriteProgrammingLanguageList.addFavoriteProgrammingLanguage(language);
        } else if("remove".equals(action)) {
            favoriteProgrammingLanguageList.deleteFavoriteProgrammingLanguage(language);
        }


        if(user == null){
            session.setAttribute("favoriteProgrammingLanguage", favoriteProgrammingLanguageList);
        } else if(user != null) {
            if("add".equals(action)) {
                if(user.getFavoriteLanguages().stream().noneMatch(lang -> lang.getLanguageId() == language.getLanguageId())) {
                    UserDAO.addFavoriteProgrammingLanguage(user.getUserId(), language.getLanguageId());
                } else {
                    System.out.println("User is already favorited programming language");
                }
            } else if("remove".equals(action)) {
                if(user.getFavoriteLanguages().stream().anyMatch(lang -> lang.getLanguageId() == language.getLanguageId())) {
                    UserDAO.removeFavoriteProgrammingLanguage(user.getUserId(), language.getLanguageId());
                } else {
                    System.out.println("User didnt have language in favorited programming language list");
                }
            }
        }
        resp.sendRedirect(resp.encodeRedirectURL(req.getContextPath() + "/list"));
    }
}

package org.example.compiletogether.controller;

import org.example.compiletogether.model.ProgrammingLanguageData.FavoriteProgrammingLanguageWeb;
import org.example.compiletogether.model.ProgrammingLanguageData.ProgrammingLanguage;
import org.example.compiletogether.model.User;
import org.example.compiletogether.data_access.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.shared.Config;
import org.example.shared.NotSus;
import org.mindrot.jbcrypt.BCrypt;

import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

@WebServlet("/login")
public class Login extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String redirect = req.getParameter("redirect");
        String ctfResponse = req.getParameter("ctf-turnstile-response");
        if(redirect != null && !redirect.equals("")) {
            req.setAttribute("redirect", redirect);

            req.setAttribute("loginFail", "You must be logged in to edit your profile");
        }

        if(ctfResponse != null && !ctfResponse.equals("")) {
            req.setAttribute("ctfResponse", ctfResponse);
            req.setAttribute("loginFail", "Recaptcha failed");
        }

        req.setAttribute("pageTitle", "Login");
        req.setAttribute("cloudflare_recaptcha_token", Config.getEnv("CLOUDFLARE_RECAPTCHA_SITE_KEY"));
        req.getRequestDispatcher("WEB-INF/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String redirect = req.getParameter("redirect");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String[] rememberMe = req.getParameterValues("rememberMe");
        //String turnsileResponse = req.getParameter("cf-turnstile");
        req.setAttribute("redirect", redirect);
        req.setAttribute("email", email);
        req.setAttribute("password", password);
        req.setAttribute("rememberMe", (rememberMe != null && rememberMe[0].equals("true")) ? "true" : "");



        User user = null;
        try {
            user = UserDAO.get(email);
        } catch (RuntimeException e) {
            req.setAttribute("loginFail", "An error occurred."); // Use e.getMessage() to see the SQLException
        }

//        if(turnsileResponse == null && turnsileResponse.isEmpty()) {
//            req.setAttribute("loginFail", "Captcha authentication required");
//            return;
//        }


        if (user == null) {
            // No user found that matches the email
            req.setAttribute("loginFail", "No user found with that email address. <a href=\"signup\">Sign-up</a>"); // For security, it might be better to just say "No user found".
        } else {
            boolean passwordMatches = false;
            try {
                passwordMatches = BCrypt.checkpw(password, String.valueOf(user.getPassword()));
            } catch (Exception e) {
                    req.setAttribute("loginFail", "An error occurred."); // Use e.getMessage() to see the NoSuchAlgorithmException or InvalidKeySpecException
            }
            // No user found that matches the password
            if (!passwordMatches) {
                req.setAttribute("loginFail",  "The password you entered is incorrect."); // For security, it might be better to just say "No user found".
            } else {
                if(!user.getStatus().equals("active")) {
                    // The user's account is not active
                    req.setAttribute("loginFail",  "Your account is locked or inactive. Please reset your password.");
                    req.setAttribute("pageTitle", "Login");
                    req.getRequestDispatcher("WEB-INF/login.jsp").forward(req, resp);
                    return;
                }

                // Successful login
                user.setPassword(null); // Remove the password before setting the User object as a session attribute


                HttpSession session = req.getSession(); // Get existing HttpSession object
                //FavoriteProgrammingLanguageWeb favoriteProgrammingLanguageList = (FavoriteProgrammingLanguageWeb) session.getAttribute("favoriteProgrammingLanguage");
//                if (favoriteProgrammingLanguageList == null) {
//                    favoriteProgrammingLanguageList = new FavoriteProgrammingLanguageWeb();
//                }
//                for(ProgrammingLanguage favLang : favoriteProgrammingLanguageList.getFavoriteProgrammingLanguages()) {
//                    if(user.getFavoriteLanguages().stream().noneMatch(lang -> lang.getLanguageId() == favLang.getLanguageId())){
//                        UserDAO.addFavoriteProgrammingLanguage(user.getUserId(), favLang.getLanguageId());
//                        System.out.println("User added " + favLang.getLanguageName() + " to favorite programming language list");
//                    } else {
//                        System.out.println("User already had " + favLang.getLanguageName() + " in their favorite programming language list");
//                    }
//                }
                session.invalidate(); // Remove any existing session attributes
                session = req.getSession(); // Create new HttpSession

                session.setAttribute("favoriteProgrammingLanguage", UserDAO.getFavoriteLanguages(user.getUserId()));
                Enumeration<String> attributeNames = session.getAttributeNames();

                // While loop version
                while (attributeNames.hasMoreElements()) {
                    String name = attributeNames.nextElement();
                    Object value = session.getAttribute(name);
                    System.out.println(name + " = " + value);
                }

                // Convert to List for enhanced for-loop (Java 9+)
                List<String> namesList = Collections.list(attributeNames);
                for (String name : namesList) {
                    Object value = session.getAttribute(name);
                    System.out.println(name + " = " + value);
                }


                // session.removeAttribute("activeUser"); // Instead of destroying all attributes, remove only the ones necessary
                if(rememberMe != null && rememberMe[0].equals("true")) {
                    session.setMaxInactiveInterval(30 * 24 * 60 * 60); // represented in seconds
                }
                session.setAttribute("activeUser", user);
                session.setAttribute("flashMessageSuccess", String.format("Welcome back%s!", (user.getFirstName() != null && !user.getFirstName().equals("") ? " " + user.getFirstName() : "")));

                if(redirect != null && !redirect.equals("")) {
                    resp.sendRedirect(resp.encodeRedirectURL(req.getContextPath() + "/" + redirect));
                } else {
                    resp.sendRedirect(resp.encodeRedirectURL(req.getContextPath() + "/")); // Redirects to the home page
                }
                return;
            }
        }

        req.setAttribute("pageTitle", "Login");
        req.getRequestDispatcher("WEB-INF/login.jsp").forward(req, resp);
    }
}












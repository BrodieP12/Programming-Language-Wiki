package org.example.shared;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example.compiletogether.model.User;

public class TestForAdmin {
    public static boolean hasAdminRights(HttpServletRequest req, HttpServletResponse resp) {
        HttpSession session = req.getSession();
        User userFromSession = (User)session.getAttribute("activeUser");

        if(userFromSession == null || !userFromSession.getStatus().equals("active") || !userFromSession.getPrivileges().contains("admin")) {
            return false;
        }
        else{
            return true;
        }
    }
}

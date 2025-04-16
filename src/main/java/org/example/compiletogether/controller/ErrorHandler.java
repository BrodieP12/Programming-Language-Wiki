package org.example.compiletogether.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import static jakarta.servlet.RequestDispatcher.*;
import java.io.IOException;

@WebServlet("/errorHandler")
public class ErrorHandler extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Basic error info
        StringBuilder errorMsg = new StringBuilder();
        errorMsg.append("<strong>Error code:</strong> ").append(req.getAttribute(ERROR_STATUS_CODE)).append("<br>");
        errorMsg.append("<strong>Exception:</strong> ").append(req.getAttribute(ERROR_EXCEPTION_TYPE)).append("<br>");
        errorMsg.append("<strong>Message:</strong> ").append(req.getAttribute(ERROR_MESSAGE)).append("<br>");
        errorMsg.append("<strong>Servlet:</strong> ").append(req.getAttribute(ERROR_SERVLET_NAME)).append("<br>");
        errorMsg.append("<strong>Request URI:</strong> ").append(req.getAttribute(ERROR_REQUEST_URI)).append("<br>");

        // Get full stack trace
        Throwable throwable = (Throwable) req.getAttribute(ERROR_EXCEPTION);
        if (throwable != null) {
            java.io.StringWriter sw = new java.io.StringWriter();
            java.io.PrintWriter pw = new java.io.PrintWriter(sw);
            throwable.printStackTrace(pw);
            String stackTrace = sw.toString().replaceAll("\n", "<br>").replaceAll("\t", "&nbsp;&nbsp;&nbsp;&nbsp;");
            errorMsg.append("<br><strong>Stack Trace:</strong><br>").append(stackTrace);
        }

        req.setAttribute("errorMsg", errorMsg.toString());
        req.setAttribute("pageTitle", "Error");
        req.getRequestDispatcher("WEB-INF/error.jsp").forward(req, resp);
    }
}
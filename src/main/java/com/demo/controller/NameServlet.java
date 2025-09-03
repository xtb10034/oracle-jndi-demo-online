package com.demo.controller;

import com.demo.util.DBUtil;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/getName")
public class NameServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        System.out.println("[INFO] NameServlet accessed by: " + request.getRemoteAddr());

        String name = DBUtil.getNameFromDatabase();
        request.setAttribute("name", name);

        try {
            request.getRequestDispatcher("/display.jsp").forward(request, response);
            System.out.println("[INFO] Forwarded to display.jsp with name: " + name);
        } catch (Exception e) {
            System.err.println("[ERROR] Forward failed: " + e.getMessage());
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}
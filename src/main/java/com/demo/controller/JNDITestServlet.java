package com.demo.controller;

import javax.naming.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/jndi")
public class JNDITestServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("text/plain");
        PrintWriter out = resp.getWriter();

        try {
            Context ctx = new InitialContext();
            out.println("Available JNDI Resources:");
            NamingEnumeration<NameClassPair> list = ctx.list("");
            while (list.hasMore()) {
                NameClassPair pair = list.next();
                out.println("- " + pair.getName() + " (" + pair.getClassName() + ")");
            }
        } catch (NamingException e) {
            out.println("JNDI Error: " + e.getMessage());
        }
    }
}

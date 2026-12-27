package com.csc584.profile;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProfileServlet", urlPatterns = {"/profile"})
public class ProfileServlet extends HttpServlet {

    private final ProfileDAO dao = new ProfileDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        ProfileBean profile = readForm(request);
        if (profile == null) {
            response.sendRedirect("index.html?error=invalid");
            return;
        }

        try {
            int newId = dao.insert(profile);
            response.sendRedirect("profile?id=" + newId + "&saved=1");
        } catch (SQLIntegrityConstraintViolationException e) {
            response.sendRedirect("index.html?error=duplicate");
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {            // MySQL duplicate entry
                response.sendRedirect("index.html?error=duplicate");
            } else {
                log("Could not save profile", e);
                response.sendRedirect("index.html?error=db");
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = parseId(request.getParameter("id"));
        if (id <= 0) {
            response.sendRedirect("index.html");
            return;
        }
        try {
            ProfileBean profile = dao.findById(id);
            if (profile == null) {
                response.sendRedirect("viewProfiles");
                return;
            }
            request.setAttribute("profile", profile);
            request.getRequestDispatcher("/profile.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Database error while loading profile", e);
        }
    }

    static ProfileBean readForm(HttpServletRequest request) {
        String name      = clean(request.getParameter("name"));
        String studentId = clean(request.getParameter("studentId"));
        String program   = clean(request.getParameter("program"));
        String email     = clean(request.getParameter("email"));
        String intro     = clean(request.getParameter("intro"));
        String[] hobbies = request.getParameterValues("hobbies");   // null if none ticked

        if (name.isEmpty() || studentId.isEmpty() || program.isEmpty()
                || email.isEmpty() || intro.isEmpty()
                || name.length() > 100 || studentId.length() > 20
                || email.length() > 100 || intro.length() > 300) {
            return null;
        }

        String hobbyText = (hobbies == null) ? "" : String.join(", ", hobbies);

        ProfileBean p = new ProfileBean();
        p.setName(name);
        p.setStudentId(studentId);
        p.setProgram(program);
        p.setEmail(email);
        p.setHobbies(hobbyText);
        p.setIntro(intro);
        return p;
    }

    static int parseId(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static String clean(String s) {
        return s == null ? "" : s.trim();
    }
}
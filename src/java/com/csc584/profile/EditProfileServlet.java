package com.csc584.profile;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "EditProfileServlet", urlPatterns = {"/editProfile"})
public class EditProfileServlet extends HttpServlet {

    private final ProfileDAO dao = new ProfileDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = ProfileServlet.parseId(request.getParameter("id"));
        try {
            ProfileBean profile = (id > 0) ? dao.findById(id) : null;
            if (profile == null) {
                response.sendRedirect("viewProfiles");
                return;
            }
            request.setAttribute("profile", profile);
            request.getRequestDispatcher("/editProfile.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Database error while loading profile", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        int id = ProfileServlet.parseId(request.getParameter("id"));
        ProfileBean profile = ProfileServlet.readForm(request);

        if (id <= 0) {
            response.sendRedirect("viewProfiles");
            return;
        }
        if (profile == null) {
            response.sendRedirect("editProfile?id=" + id + "&error=invalid");
            return;
        }
        profile.setId(id);

        try {
            dao.update(profile);
            response.sendRedirect("profile?id=" + id + "&updated=1");
        } catch (SQLIntegrityConstraintViolationException e) {
            response.sendRedirect("editProfile?id=" + id + "&error=duplicate");
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                response.sendRedirect("editProfile?id=" + id + "&error=duplicate");
            } else {
                log("Could not update profile", e);
                response.sendRedirect("editProfile?id=" + id + "&error=db");
            }
        }
    }
}
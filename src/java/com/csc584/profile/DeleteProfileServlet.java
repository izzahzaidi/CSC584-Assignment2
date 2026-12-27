package com.csc584.profile;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "DeleteProfileServlet", urlPatterns = {"/deleteProfile"})
public class DeleteProfileServlet extends HttpServlet {

    private final ProfileDAO dao = new ProfileDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = ProfileServlet.parseId(request.getParameter("id"));
        try {
            if (id > 0) {
                dao.delete(id);
            }
            response.sendRedirect("viewProfiles?deleted=1");
        } catch (SQLException e) {
            throw new ServletException("Database error while deleting profile", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("viewProfiles");
    }
}
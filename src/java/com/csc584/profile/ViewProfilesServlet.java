package com.csc584.profile;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ViewProfilesServlet", urlPatterns = {"/viewProfiles"})
public class ViewProfilesServlet extends HttpServlet {

    private final ProfileDAO dao = new ProfileDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String q = request.getParameter("q");
        String program = request.getParameter("program");

        try {
            List<ProfileBean> profiles = dao.search(q, program);
            request.setAttribute("profiles", profiles);
            request.setAttribute("programs", dao.findPrograms());
            request.setAttribute("q", q == null ? "" : q.trim());
            request.setAttribute("selectedProgram", program == null ? "" : program.trim());
            request.getRequestDispatcher("/viewProfiles.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Database error while loading profiles", e);
        }
    }
}
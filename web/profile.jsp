<%@ page contentType="text/html;charset=UTF-8" language="java" import="com.csc584.profile.ProfileBean, com.csc584.profile.HtmlUtil, java.util.List" %>
<%
    // The ProfileBean is loaded from the database by ProfileServlet (GET /profile?id=N)
    ProfileBean p = (ProfileBean) request.getAttribute("profile");
    if (p == null) {                       // page opened directly, not through the servlet
        response.sendRedirect("viewProfiles");
        return;
    }
    List<String> hobbies = p.getHobbyList();
    String initial = p.getName().isEmpty() ? "?" : p.getName().substring(0, 1).toUpperCase();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><%= HtmlUtil.esc(p.getName()) %> | Profile</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="page">

    <nav class="nav">
        <a href="index.html">➕ New Profile</a>
        <a href="viewProfiles">📋 All Profiles</a>
    </nav>

    <% if (request.getParameter("saved") != null) { %>
        <div class="alert alert-success">✅ Profile saved to the database successfully!</div>
    <% } else if (request.getParameter("updated") != null) { %>
        <div class="alert alert-success">✅ Profile updated successfully!</div>
    <% } %>

    <section class="profile card">
        <div class="cover"></div>
        <div class="avatar"><%= HtmlUtil.esc(initial) %></div>

        <h1 class="p-name"><%= HtmlUtil.esc(p.getName()) %></h1>
        <p class="p-program">🎓 <%= HtmlUtil.esc(p.getProgram()) %></p>

        <div class="info-grid">
            <div class="info">
                <span class="info-label">🆔 Student ID</span>
                <span class="info-value"><%= HtmlUtil.esc(p.getStudentId()) %></span>
            </div>
            <div class="info">
                <span class="info-label">📧 Email</span>
                <span class="info-value"><a href="mailto:<%= HtmlUtil.esc(p.getEmail()) %>"><%= HtmlUtil.esc(p.getEmail()) %></a></span>
            </div>
        </div>

        <h2>🎯 Hobbies</h2>
        <div class="chips static">
            <% if (hobbies.isEmpty()) { %>
                <span class="muted">No hobbies selected.</span>
            <% } else {
                   for (String h : hobbies) { %>
                <span class="chip-out"><%= HtmlUtil.esc(h) %></span>
            <%     }
               } %>
        </div>

        <h2>✍️ About Me</h2>
        <blockquote class="intro"><%= HtmlUtil.escWithBreaks(p.getIntro()) %></blockquote>

        <div class="actions center">
            <a href="editProfile?id=<%= p.getId() %>" class="btn btn-ghost">✏️ Edit</a>
            <a href="viewProfiles" class="btn btn-primary">📋 View All Profiles</a>
        </div>
    </section>
    <footer>CSC584 &middot; Profile Management System</footer>
</div>
</body>
</html>
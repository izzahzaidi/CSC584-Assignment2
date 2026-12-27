<%@ page contentType="text/html;charset=UTF-8" language="java" import="com.csc584.profile.ProfileBean, com.csc584.profile.HtmlUtil, java.util.List" %>
<%
    List<ProfileBean> profiles = (List<ProfileBean>) request.getAttribute("profiles");
    if (profiles == null) {                // page opened directly, not through the servlet
        response.sendRedirect("viewProfiles");
        return;
    }
    List<String> programs = (List<String>) request.getAttribute("programs");
    String q = (String) request.getAttribute("q");
    String selectedProgram = (String) request.getAttribute("selectedProgram");
    boolean filtering = !q.isEmpty() || !selectedProgram.isEmpty();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>All Profiles | CSC584</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="page wide">

    <nav class="nav">
        <a href="index.html">➕ New Profile</a>
        <a href="viewProfiles" class="active">📋 All Profiles</a>
    </nav>

    <header class="hero">
        <h1>📋 Student Profiles</h1>
        <p>Search by name or student ID, or filter by programme.</p>
    </header>

    <% if (request.getParameter("deleted") != null) { %>
        <div class="alert alert-success">🗑️ Profile deleted.</div>
    <% } %>

    <main class="card">

        <form action="viewProfiles" method="get" class="search-bar">
            <input type="text" name="q" value="<%= HtmlUtil.esc(q) %>"
                   placeholder="🔍 Search name or student ID...">
            <select name="program">
                <option value="">All programmes</option>
                <% for (String prog : programs) { %>
                    <option value="<%= HtmlUtil.esc(prog) %>"
                        <%= prog.equals(selectedProgram) ? "selected" : "" %>><%= HtmlUtil.esc(prog) %></option>
                <% } %>
            </select>
            <button type="submit" class="btn btn-primary">Search</button>
            <% if (filtering) { %>
                <a href="viewProfiles" class="btn btn-ghost">Clear</a>
            <% } %>
        </form>

        <p class="result-count">
            <%= profiles.size() %> profile<%= profiles.size() == 1 ? "" : "s" %> found
            <% if (filtering) { %>(filtered)<% } %>
        </p>

        <% if (profiles.isEmpty()) { %>
            <div class="empty">
                <p>😕 No profiles to show.</p>
                <a href="index.html" class="btn btn-primary">Create the first profile</a>
            </div>
        <% } else { %>
            <div class="table-wrap">
                <table class="table">
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Name</th>
                            <th>Student ID</th>
                            <th>Programme</th>
                            <th>Email</th>
                            <th>Hobbies</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                    <% int no = 1;
                       for (ProfileBean p : profiles) { %>
                        <tr>
                            <td data-label="#"><%= no++ %></td>
                            <td data-label="Name"><strong><%= HtmlUtil.esc(p.getName()) %></strong></td>
                            <td data-label="Student ID"><%= HtmlUtil.esc(p.getStudentId()) %></td>
                            <td data-label="Programme"><%= HtmlUtil.esc(p.getProgram()) %></td>
                            <td data-label="Email"><%= HtmlUtil.esc(p.getEmail()) %></td>
                            <td data-label="Hobbies">
                                <% for (String h : p.getHobbyList()) { %>
                                    <span class="tag"><%= HtmlUtil.esc(h) %></span>
                                <% } %>
                            </td>
                            <td data-label="Actions" class="row-actions">
                                <a href="profile?id=<%= p.getId() %>" class="mini">View</a>
                                <a href="editProfile?id=<%= p.getId() %>" class="mini">Edit</a>
                                <form action="deleteProfile" method="post"
                                      onsubmit="return confirm('Delete the profile of <%= HtmlUtil.esc(p.getName()).replace("\\", "\\\\").replace("&#39;", "\\'") %>?');">
                                    <input type="hidden" name="id" value="<%= p.getId() %>">
                                    <button type="submit" class="mini danger">Delete</button>
                                </form>
                            </td>
                        </tr>
                    <% } %>
                    </tbody>
                </table>
            </div>
        <% } %>
    </main>
    <footer>CSC584 &middot; Profile Management System</footer>
</div>
</body>
</html>


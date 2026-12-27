<%@ page contentType="text/html;charset=UTF-8" language="java" import="com.csc584.profile.ProfileBean, com.csc584.profile.HtmlUtil, java.util.List" %>
<%
    ProfileBean p = (ProfileBean) request.getAttribute("profile");
    if (p == null) {
        response.sendRedirect("viewProfiles");
        return;
    }
    List<String> myHobbies = p.getHobbyList();
    String error = request.getParameter("error");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Profile | CSC584</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="page">

    <nav class="nav">
        <a href="index.html">➕ New Profile</a>
        <a href="viewProfiles">📋 All Profiles</a>
    </nav>

    <header class="hero">
        <h1>✏️ Edit Profile</h1>
        <p>Update the details below and save your changes.</p>
    </header>

    <% if ("duplicate".equals(error)) { %>
        <div class="alert alert-error">⚠️ That Student ID already belongs to another profile.</div>
    <% } else if ("invalid".equals(error)) { %>
        <div class="alert alert-error">⚠️ Please fill in every field correctly.</div>
    <% } else if ("db".equals(error)) { %>
        <div class="alert alert-error">⚠️ Could not update the database. Please try again.</div>
    <% } %>

    <main class="card">
        <form action="editProfile" method="post" id="profileForm">
            <input type="hidden" name="id" value="<%= p.getId() %>">

            <div class="field">
                <label for="name">👤 Full Name</label>
                <input type="text" id="name" name="name" value="<%= HtmlUtil.esc(p.getName()) %>" maxlength="100" required>
            </div>

            <div class="row">
                <div class="field">
                    <label for="studentId">🆔 Student ID</label>
                    <input type="text" id="studentId" name="studentId" value="<%= HtmlUtil.esc(p.getStudentId()) %>"
                           pattern="[0-9]{10}" title="Enter a 10-digit student ID" required>
                </div>
                <div class="field">
                    <label for="program">🎓 Program</label>
                    <select id="program" name="program" required>
                        <% for (String prog : HtmlUtil.PROGRAMS) { %>
                            <option <%= prog.equals(p.getProgram()) ? "selected" : "" %>><%= HtmlUtil.esc(prog) %></option>
                        <% } %>
                    </select>
                </div>
            </div>

            <div class="field">
                <label for="email">📧 Email</label>
                <input type="email" id="email" name="email" value="<%= HtmlUtil.esc(p.getEmail()) %>" maxlength="100" required>
            </div>

            <div class="field">
                <span class="label">🎯 Hobbies</span>
                <div class="chips">
                    <% for (String h : HtmlUtil.HOBBIES) { %>
                        <label class="chip"><input type="checkbox" name="hobbies" value="<%= HtmlUtil.esc(h) %>"
                            <%= myHobbies.contains(h) ? "checked" : "" %>><span><%= HtmlUtil.esc(h) %></span></label>
                    <% } %>
                </div>
            </div>

            <div class="field">
                <label for="intro">✍️ Short Self-Introduction</label>
                <textarea id="intro" name="intro" rows="4" maxlength="300" required><%= HtmlUtil.esc(p.getIntro()) %></textarea>
                <small class="counter"><span id="count"><%= p.getIntro().length() %></span> / 300</small>
            </div>

            <div class="actions">
                <a href="profile?id=<%= p.getId() %>" class="btn btn-ghost">Cancel</a>
                <button type="submit" class="btn btn-primary">Save Changes 💾</button>
            </div>
        </form>
    </main>
    <footer>CSC584 &middot; Profile Management System</footer>
</div>

<script>
    var intro = document.getElementById('intro');
    var count = document.getElementById('count');
    intro.addEventListener('input', function () { count.textContent = intro.value.length; });
</script>
</body>
</html>
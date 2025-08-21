<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.funfit.dao.ParticipantDAO, com.funfit.model.Participant" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Update Participant</title>
        <link rel="stylesheet" type="text/css" href="css/style.css">
    </head>
    <body>
        <h1>Update Participant</h1>
        
        <%
            int id = Integer.parseInt(request.getParameter("id"));
            ParticipantDAO dao = new ParticipantDAO();
            Participant p = dao.getParticipantById(id);
        %>
        
        <form action="ParticipantServlet" method="post">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="id" value="<%= p.getId() %>">

            <div class="form-group">
                <label><strong>Name</strong></label>
                <input type="text" name="name" value="<%= p.getName() %>" required>
            </div>

            <div class="form-group">
                <label><strong>Age</strong></label>
                <input type="number" name="age" value="<%= p.getAge() %>" required>
            </div>

            <div class="form-group">
                <label><strong>Email</strong></label>
                <input type="email" name="email" value="<%= p.getEmail() %>" required>
            </div>

            <div class="form-group">
                <label><strong>Batch ID</strong></label>
                <input type="text" name="batchId" value="<%= p.getBatchId() %>" required>
            </div>

            <!-- Side-by-Side Buttons -->
            <div class="form-buttons">
                <button type="submit">Update Participant</button>
                <button type="reset" class="cancel-btn">❌ Cancel</button> <!-- Clears input fields -->
            </div>
        </form>

        <!-- Home Button at the Bottom -->
        <div class="home-button-container">
            <a href="index.jsp">
                <button class="home-btn">🏠 Home</button>
            </a>
        </div>
    </body>
</html>

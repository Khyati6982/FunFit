<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.funfit.model.Participant, com.funfit.dao.ParticipantDAO" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Search Participants</title>
        <link rel="stylesheet" type="text/css" href="css/style.css">
    </head>
    <body>
        <h1>Search Participants</h1>
        
        <form action="search-participants.jsp" method="get">
            <div class="form-group">
                <label><strong>Name</strong></label>
                <input type="text" name="name">
            </div>

            <div class="form-group">
                <label><strong>Batch ID</strong></label>
                <input type="text" name="batchId">
            </div>

            <div class="form-buttons">
                <button type="submit">🔍 Search</button>
                <button type="reset" class="cancel-btn">❌ Clear</button>
            </div>
        </form>

        <%
            String name = request.getParameter("name");
            String batchId = request.getParameter("batchId");

            if ((name != null && !name.isEmpty()) || (batchId != null && !batchId.isEmpty())) {
                ParticipantDAO dao = new ParticipantDAO();
                List<Participant> participants = dao.getParticipantsByQuery(name, batchId, null, null);

                if (participants.isEmpty()) {
        %>
                    <p><strong>No participants found.</strong></p>
        <%
                } else {
        %>
                    <table class="results-table" border="1">
                        <tr>
                            <th>Name</th>
                            <th>Age</th>
                            <th>Email</th>
                            <th>Batch ID</th>
                        </tr>
                        
                        <%
                            for (Participant p : participants) {
                        %>
                        
                        <tr>
                            <td><%= p.getName() %></td>
                            <td><%= p.getAge() %></td>
                            <td><%= p.getEmail() %></td>
                            <td><%= p.getBatchId() %></td>
                        </tr>
                        
                        <% } %>
                    </table>
        <% 
                } 
            }
        %>

        <!-- Home Button -->
        <div class="home-button-container">
            <a href="index.jsp">
                <button class="home-btn">🏠 Home</button>
            </a>
        </div>
    </body>
</html>

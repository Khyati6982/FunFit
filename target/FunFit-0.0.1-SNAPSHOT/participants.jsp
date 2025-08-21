<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.funfit.model.Participant, com.funfit.dao.ParticipantDAO" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Participant Management</title>
        <link rel="stylesheet" type="text/css" href="css/style.css">
    </head>
    <body>
        <h1>Participant List</h1>
        <table border="1">
            <tr>
                <th>Name</th>
                <th>Age</th>
                <th>Email</th>
                <th>Batch ID</th>
                <th>Actions</th>
            </tr>
            
            <%
                ParticipantDAO dao = new ParticipantDAO();
                List<Participant> participants = dao.getAllParticipants();
                for (Participant p : participants) {
            %>
            
            <tr>
                <td><%= p.getName() %></td>
                <td><%= p.getAge() %></td>
                <td><%= p.getEmail() %></td>
                <td><%= p.getBatchId() %></td>
                <td class="action-buttons">
                    <form action="update-participant.jsp" method="get">
                        <input type="hidden" name="id" value="<%= p.getId() %>">
                        <button type="submit" class="update-btn">Update</button>
                    </form>
                    <form action="ParticipantServlet" method="post">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="id" value="<%= p.getId() %>">
                        <button type="submit" class="delete-btn" onclick="return confirm('Are you sure?')">Delete</button>
                    </form>
                </td>
            </tr>
            
            <% } %>
        </table>

        <!-- Home Button at the Bottom -->
       <div class="home-button-container">
           <a href="index.jsp">
               <button class="home-btn">🏠 Home</button>
           </a>
       </div>
    </body>
</html>

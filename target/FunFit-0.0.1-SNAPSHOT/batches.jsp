<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="java.util.List, com.funfit.model.Batch, com.funfit.dao.BatchDAO, java.text.SimpleDateFormat, java.sql.Date" %>
<!DOCTYPE html>
<html>
    <head>
        <title>Batch Management</title>
        <link rel="stylesheet" type="text/css" href="css/style.css">
    </head>
    <body>
        <h1>Batch Management</h1>
        <table border="1">
            <tr>
                <th>Batch ID</th>
                <th>Batch Name</th>
                <th>Start Date</th>
                <th>End Date</th>
                <th>Actions</th>
            </tr>
            
            <%
                BatchDAO dao = new BatchDAO();
                List<Batch> batches = dao.getAllBatches();
                SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy"); // Formatting logic
                
                for (Batch batch : batches) {
            %>
            
            <tr>
                <td><%= batch.getBatchId() %></td>
                <td><%= batch.getBatchName() %></td>
                <td><%= dateFormat.format(Date.valueOf(batch.getStartDate())) %></td>
                <td><%= dateFormat.format(Date.valueOf(batch.getEndDate())) %></td>
                <td class="action-buttons">
                    <form action="update-batch.jsp" method="get">
                        <input type="hidden" name="batchId" value="<%= batch.getBatchId() %>">
                        <button type="submit" class="update-btn">Update</button>
                    </form>
                    <form action="BatchServlet" method="post">
                        <input type="hidden" name="action" value="delete">
                        <input type="hidden" name="batchId" value="<%= batch.getBatchId() %>">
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

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.funfit.dao.BatchDAO, com.funfit.model.Batch" %>
<html>
<head>
    <title>Update Batch</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
    <body>
        <h1>Update Batch</h1>

        <%
            String batchId = request.getParameter("batchId");
            BatchDAO dao = new BatchDAO();
            Batch batch = dao.getBatchById(batchId);
        %>

        <form action="BatchServlet" method="post">
            <input type="hidden" name="action" value="update">
            <input type="hidden" name="batchId" value="<%= batch.getBatchId() %>">

            <div class="form-group">
                <label><strong>Batch Name</strong></label>
                <input type="text" name="batchName" value="<%= batch.getBatchName() %>" required>
            </div>

            <div class="form-group">
                <label><strong>Start Date</strong></label>
                <input type="date" name="startDate" value="<%= batch.getStartDate() %>" required>
            </div>

            <div class="form-group">
                <label><strong>End Date</strong></label>
                <input type="date" name="endDate" value="<%= batch.getEndDate() %>" required>
            </div>

            <!-- Side-by-Side Buttons -->
            <div class="form-buttons">
                <button type="submit">Update Batch</button>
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

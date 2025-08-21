<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Welcome to FunFit</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Welcome to FunFit!</h1>
        <p>Your fitness journey starts here!!!</p>

        <!-- Row 1: Participant Buttons -->
        <div class="button-container">
            <form action="participant.html" method="get">
                <button type="submit">Add Participant</button>
            </form>
            <form action="participants.jsp" method="get">
                <button type="submit">Manage Participants</button>
            </form>
            <form action="search-participants.jsp" method="get">
                <button type="submit">🔍 Search Participants</button>
            </form>
        </div>

        <!-- Row 2: Batch Buttons -->
        <div class="button-container">
            <form action="batch.html" method="get">
                <button type="submit">Add Batch</button>
            </form>
            <form action="batches.jsp" method="get">
                <button type="submit">Manage Batches</button>
            </form>
        </div>
    </div>
</body>
</html>

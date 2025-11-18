<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="bean.User" %>
<%
    User user = (User) session.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>PinkAura</title>
    <base href="${pageContext.request.contextPath}/">
    <link rel="stylesheet" type="text/css" href="css/main.css">
</head>
<body>

    <!-- Header -->
    <header>
        <h1>Pink Aura</h1>
        <nav>
            <a href="home">Home</a>
            <a href="home?action=room">Rooms</a>
            <a href="home?action=service">Services</a>
            <a href="home?action=about">About</a>
            <a href="home?action=contact">Contact</a>
            <c:choose>
		        <% if (user != null) { %>
		            <a href="signin?action=logout">Logout</a>
		        <% } else { %>
		            <a href="signin">Login</a>
		        <% } %>
		    </c:choose>
        </nav>
    </header>

    <!-- Dynamic content -->
    <jsp:include page="${contentPage}" />

    <!-- Footer -->
    <footer>
        &copy; 2025 Pink Aura. All rights reserved.
    </footer>

</body>
</html>

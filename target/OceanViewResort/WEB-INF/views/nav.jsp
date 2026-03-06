<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.oceanview.model.User" %>
<%
    User navUser = (User) session.getAttribute("loggedInUser");
    String currentURI = request.getRequestURI();
%>
<nav class="navbar">
    <a href="${pageContext.request.contextPath}/dashboard" class="navbar-brand">
        <div class="brand-wordmark">
            <span class="brand-main">Ocean View</span>
            <span class="brand-sub">Resort &nbsp;·&nbsp; Galle</span>
        </div>
        <div class="brand-divider"></div>
    </a>
    <ul class="navbar-nav">
        <li><a href="${pageContext.request.contextPath}/dashboard" class="<%= currentURI.contains("dashboard") ? "active" : "" %>"><span>Dashboard</span></a></li>
        <li><a href="${pageContext.request.contextPath}/reservations" class="<%= currentURI.contains("reservations") ? "active" : "" %>"><span>Reservations</span></a></li>
        <li><a href="${pageContext.request.contextPath}/billing" class="<%= currentURI.contains("billing") ? "active" : "" %>"><span>Billing</span></a></li>
        <% if (navUser != null && navUser.isAdmin()) { %>
        <li><a href="${pageContext.request.contextPath}/reports" class="<%= currentURI.contains("reports") ? "active" : "" %>"><span>Reports</span></a></li>
        <% } %>
        <li><a href="${pageContext.request.contextPath}/help" class="<%= currentURI.contains("help") ? "active" : "" %>"><span>Help</span></a></li>
    </ul>
    <div class="navbar-user">
        <% if (navUser != null) { %>
            <span class="user-name"><%= navUser.getUsername() %></span>
            <span class="badge-role"><%= navUser.getRole() %></span>
        <% } %>
        <a href="${pageContext.request.contextPath}/logout" class="btn-logout">Sign Out</a>
    </div>
</nav>

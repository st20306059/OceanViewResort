<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.oceanview.model.Reservation, java.util.List" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Dashboard — Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="main-content">
    <c:if test="${not empty sessionScope.successMsg}">
        <div class="alert alert-success">✓ &nbsp;${sessionScope.successMsg}</div>
        <% session.removeAttribute("successMsg"); %>
    </c:if>
    <c:if test="${not empty error}"><div class="alert alert-danger">⚠ &nbsp;${error}</div></c:if>

    <div class="page-header">
        <div><h1>Reservations</h1><p>All guest bookings</p></div>
        <a href="${pageContext.request.contextPath}/reservations" class="btn btn-primary">+ &nbsp;New Reservation</a>
    </div>

    <div class="stats-row">
        <div class="stat-card">
            <span class="stat-label">Total Bookings</span>
            <span class="stat-value">${reservations.size()}</span>
            <div class="stat-accent"></div>
        </div>
        <div class="stat-card">
            <span class="stat-label">Confirmed</span>
            <span class="stat-value">
                <c:set var="confirmed" value="0"/>
                <c:forEach var="r" items="${reservations}">
                    <c:if test="${r.status == 'CONFIRMED'}"><c:set var="confirmed" value="${confirmed + 1}"/></c:if>
                </c:forEach>
                ${confirmed}
            </span>
            <div class="stat-accent"></div>
        </div>
        <div class="stat-card">
            <span class="stat-label">Today</span>
            <span class="stat-value" style="font-size:1.1rem;padding-top:0.5rem;">
                <fmt:formatDate value="<%= new java.util.Date() %>" pattern="dd MMM yyyy"/>
            </span>
            <div class="stat-accent"></div>
        </div>
    </div>

    <div class="card">
        <div class="card-title"><span>◈</span> Guest Reservations</div>
        <c:choose>
            <c:when test="${empty reservations}">
                <div class="alert alert-info">No reservations yet. <a href="${pageContext.request.contextPath}/reservations" style="color:var(--gold);">Create the first one →</a></div>
            </c:when>
            <c:otherwise>
                <div class="table-wrapper">
                    <table>
                        <thead><tr>
                            <th>Reservation No.</th><th>Guest Name</th><th>Room Type</th>
                            <th>Check-In</th><th>Check-Out</th><th>Nights</th>
                            <th>Amount (LKR)</th><th>Status</th><th>Actions</th>
                        </tr></thead>
                        <tbody>
                        <c:forEach var="r" items="${reservations}">
                            <tr>
                                <td><strong>${r.reservationNumber}</strong></td>
                                <td>${r.guestName}</td>
                                <td>${r.roomTypeName}</td>
                                <td>${r.checkInDate}</td>
                                <td>${r.checkOutDate}</td>
                                <td>${r.nights}</td>
                                <td><fmt:formatNumber value="${r.totalAmount}" pattern="#,##0.00"/></td>
                                <td><span class="status status-${r.status.toLowerCase()}">${r.status}</span></td>
                                <td style="display:flex;gap:0.5rem;">
                                    <a href="${pageContext.request.contextPath}/reservations?action=view&resNum=${r.reservationNumber}" class="btn btn-outline btn-sm">View</a>
                                    <a href="${pageContext.request.contextPath}/billing?resNum=${r.reservationNumber}" class="btn btn-gold btn-sm">Bill</a>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</div>
</body>
</html>

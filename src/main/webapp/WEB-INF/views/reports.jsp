<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Reports — Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="main-content">
    <div class="page-header">
        <div><h1>Reports</h1><p>Analytics &amp; performance data</p></div>
    </div>

    <c:if test="${not empty error}"><div class="alert alert-danger">⚠ &nbsp;${error}</div></c:if>

    <div class="card">
        <div class="card-title"><span>◈</span> Today's Activity</div>
        <c:choose>
            <c:when test="${empty dailyReservations}">
                <p style="color:var(--text-muted);font-size:0.85rem;">No check-ins or check-outs scheduled for today.</p>
            </c:when>
            <c:otherwise>
                <div class="table-wrapper">
                    <table>
                        <thead><tr><th>Reservation No.</th><th>Guest</th><th>Room Type</th><th>Check-In</th><th>Check-Out</th><th>Status</th></tr></thead>
                        <tbody>
                        <c:forEach var="r" items="${dailyReservations}">
                            <tr>
                                <td><strong>${r.reservationNumber}</strong></td>
                                <td>${r.guestName}</td>
                                <td>${r.roomTypeName}</td>
                                <td>${r.checkInDate}</td>
                                <td>${r.checkOutDate}</td>
                                <td><span class="status status-${r.status.toLowerCase()}">${r.status}</span></td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="card">
        <div class="card-title"><span>◈</span> Monthly Revenue</div>
        <c:choose>
            <c:when test="${empty monthlyRevenue}">
                <p style="color:var(--text-muted);font-size:0.85rem;">No revenue data available.</p>
            </c:when>
            <c:otherwise>
                <div class="table-wrapper">
                    <table>
                        <thead><tr><th>Year</th><th>Month</th><th>Reservations</th><th>Revenue (LKR)</th></tr></thead>
                        <tbody>
                        <c:forEach var="row" items="${monthlyRevenue}">
                            <tr>
                                <td>${row.year}</td>
                                <td>${row.month}</td>
                                <td>${row.totalReservations}</td>
                                <td><fmt:formatNumber value="${row.totalRevenue}" pattern="#,##0.00"/></td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="card">
        <div class="card-title"><span>◈</span> Revenue by Room Type</div>
        <c:choose>
            <c:when test="${empty roomTypeRevenue}">
                <p style="color:var(--text-muted);font-size:0.85rem;">No room type data available.</p>
            </c:when>
            <c:otherwise>
                <div class="table-wrapper">
                    <table>
                        <thead><tr><th>Room Type</th><th>Bookings</th><th>Revenue (LKR)</th></tr></thead>
                        <tbody>
                        <c:forEach var="row" items="${roomTypeRevenue}">
                            <tr>
                                <td><strong>${row.typeName}</strong></td>
                                <td>${row.bookings}</td>
                                <td><fmt:formatNumber value="${row.revenue}" pattern="#,##0.00"/></td>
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

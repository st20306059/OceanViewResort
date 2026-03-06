<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>View Reservation — Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="main-content">
    <div class="page-header">
        <div><h1>Reservation Details</h1><p>View guest booking information</p></div>
    </div>

    <div class="card" style="max-width:620px;">
        <div class="card-title"><span>◈</span> Search Reservation</div>
        <form method="get" action="${pageContext.request.contextPath}/reservations" style="display:flex;gap:1rem;align-items:flex-end;">
            <input type="hidden" name="action" value="view">
            <div class="form-group" style="flex:1;">
                <label for="resNum">Reservation Number</label>
                <input type="text" id="resNum" name="resNum" placeholder="e.g. RES-2025-0001"
                       value="${param.resNum}">
            </div>
            <button type="submit" class="btn btn-primary">Search</button>
        </form>
    </div>

    <c:if test="${not empty error}"><div class="alert alert-danger">⚠ &nbsp;${error}</div></c:if>

    <c:if test="${not empty reservation}">
        <div class="card">
            <div class="card-title" style="justify-content:space-between;">
                <span><span style="color:var(--text-muted);font-size:0.9rem;">◈</span> &nbsp;${reservation.reservationNumber}</span>
                <span class="status status-${reservation.status.toLowerCase()}">${reservation.status}</span>
            </div>
            <div class="detail-grid">
                <div class="detail-item">
                    <div class="detail-label">Guest Name</div>
                    <div class="detail-value">${reservation.guestName}</div>
                </div>
                <div class="detail-item">
                    <div class="detail-label">Contact Number</div>
                    <div class="detail-value">${reservation.contactNumber}</div>
                </div>
                <div class="detail-item full">
                    <div class="detail-label">Address</div>
                    <div class="detail-value">${reservation.address}</div>
                </div>
                <div class="detail-item">
                    <div class="detail-label">Room Type</div>
                    <div class="detail-value">${reservation.roomTypeName}</div>
                </div>
                <div class="detail-item">
                    <div class="detail-label">Rate Per Night</div>
                    <div class="detail-value">LKR <fmt:formatNumber value="${reservation.ratePerNight}" pattern="#,##0.00"/></div>
                </div>
                <div class="detail-item">
                    <div class="detail-label">Check-In</div>
                    <div class="detail-value">${reservation.checkInDate}</div>
                </div>
                <div class="detail-item">
                    <div class="detail-label">Check-Out</div>
                    <div class="detail-value">${reservation.checkOutDate}</div>
                </div>
                <div class="detail-item">
                    <div class="detail-label">Nights</div>
                    <div class="detail-value">${reservation.nights}</div>
                </div>
                <div class="detail-item">
                    <div class="detail-label">Subtotal</div>
                    <div class="detail-value">LKR <fmt:formatNumber value="${reservation.totalAmount}" pattern="#,##0.00"/></div>
                </div>
            </div>
            <div style="margin-top:1.5rem;display:flex;gap:1rem;">
                <a href="${pageContext.request.contextPath}/billing?resNum=${reservation.reservationNumber}" class="btn btn-primary">Generate Bill</a>
                <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">Back</a>
            </div>
        </div>
    </c:if>
</div>
</body>
</html>

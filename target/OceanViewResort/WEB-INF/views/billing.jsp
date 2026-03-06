<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Billing — Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="main-content">
    <div class="page-header">
        <div><h1>Billing</h1><p>Generate guest invoice</p></div>
    </div>

    <div class="card no-print" style="max-width:620px;">
        <div class="card-title"><span>◈</span> Generate Invoice</div>
        <form method="get" action="${pageContext.request.contextPath}/billing" style="display:flex;gap:1rem;align-items:flex-end;">
            <div class="form-group" style="flex:1;">
                <label for="resNum">Reservation Number</label>
                <input type="text" id="resNum" name="resNum" placeholder="e.g. RES-2025-0001"
                       value="${param.resNum}">
            </div>
            <button type="submit" class="btn btn-primary">Generate</button>
        </form>
    </div>

    <c:if test="${not empty error}"><div class="alert alert-danger no-print">⚠ &nbsp;${error}</div></c:if>

    <c:if test="${not empty bill}">
        <div class="receipt" id="receipt">
            <div class="receipt-header">
                <span class="receipt-logo">Ocean View Resort</span>
                <span class="receipt-sub">Galle, Sri Lanka &nbsp;·&nbsp; Luxury Oceanfront Hotel</span>
                <span class="receipt-invoice">Invoice / Tax Receipt</span>
            </div>

            <div class="receipt-row">
                <span class="label">Reservation No.</span>
                <span class="value">${bill.reservationNumber}</span>
            </div>
            <div class="receipt-row">
                <span class="label">Guest Name</span>
                <span class="value">${bill.guestName}</span>
            </div>
            <div class="receipt-row">
                <span class="label">Address</span>
                <span class="value">${bill.address}</span>
            </div>
            <div class="receipt-row">
                <span class="label">Contact</span>
                <span class="value">${bill.contactNumber}</span>
            </div>
            <div class="receipt-row">
                <span class="label">Room Type</span>
                <span class="value">${bill.roomType}</span>
            </div>
            <div class="receipt-row">
                <span class="label">Check-In</span>
                <span class="value">${bill.checkIn}</span>
            </div>
            <div class="receipt-row">
                <span class="label">Check-Out</span>
                <span class="value">${bill.checkOut}</span>
            </div>
            <div class="receipt-row">
                <span class="label">Duration</span>
                <span class="value">${bill.nights} nights @ LKR <fmt:formatNumber value="${bill.ratePerNight}" pattern="#,##0.00"/></span>
            </div>
            <div class="receipt-row">
                <span class="label">Subtotal</span>
                <span class="value">LKR <fmt:formatNumber value="${bill.subtotal}" pattern="#,##0.00"/></span>
            </div>
            <div class="receipt-row">
                <span class="label">Service Tax (10%)</span>
                <span class="value">LKR <fmt:formatNumber value="${bill.tax}" pattern="#,##0.00"/></span>
            </div>
            <div class="receipt-total">
                <span class="label">Total Due</span>
                <span class="value">LKR <fmt:formatNumber value="${bill.total}" pattern="#,##0.00"/></span>
            </div>

            <p style="text-align:center;color:var(--text-muted);font-size:0.7rem;margin-top:2rem;font-family:'Cormorant Garamond',serif;font-style:italic;">
                Thank you for choosing Ocean View Resort. We look forward to welcoming you again.
            </p>
        </div>

        <div class="no-print" style="text-align:center;margin-top:1.5rem;display:flex;gap:1rem;justify-content:center;">
            <button onclick="window.print()" class="btn btn-primary">Print Invoice</button>
            <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">Back</a>
        </div>
    </c:if>
</div>
</body>
</html>

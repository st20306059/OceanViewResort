<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Help — Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="main-content">
    <div class="page-header">
        <div><h1>Help &amp; Guide</h1><p>Staff user manual</p></div>
    </div>
    <div class="card" style="max-width:780px;">
        <div class="help-section">
            <h2><span class="step-num">01</span> Signing In</h2>
            <p>Use your assigned username and password. Two roles exist: <strong>Admin</strong> has full access including Reports; <strong>Staff</strong> manages reservations and billing. Sessions expire after 30 minutes of inactivity.</p>
        </div>
        <div class="help-section">
            <h2><span class="step-num">02</span> Dashboard</h2>
            <p>Displays all reservations at a glance. Click <strong>View</strong> for full details, <strong>Bill</strong> to generate an invoice, or <strong>+ New Reservation</strong> to add a new booking.</p>
        </div>
        <div class="help-section">
            <h2><span class="step-num">03</span> Creating a Reservation</h2>
            <p>Click <strong>New Reservation</strong>. Fill in Guest Name, Contact Number (10 digits), Address, Room Type, and Check-In/Check-Out dates. A live cost estimate appears automatically. The system generates a unique reservation number on submission.</p>
        </div>
        <div class="help-section">
            <h2><span class="step-num">04</span> Viewing a Reservation</h2>
            <p>Go to <strong>Reservations</strong> in the navbar. Enter the reservation number (e.g. <strong>RES-2025-0001</strong>) to retrieve full guest and booking details.</p>
        </div>
        <div class="help-section">
            <h2><span class="step-num">05</span> Generating a Bill</h2>
            <p>Navigate to <strong>Billing</strong> and enter the reservation number. The system calculates subtotal, 10% service tax, and total. Click <strong>Print Invoice</strong> to produce a printable receipt.</p>
        </div>
        <div class="help-section">
            <h2><span class="step-num">06</span> Reports <span style="font-size:0.65rem;color:var(--gold);font-family:'Tenor Sans',sans-serif;letter-spacing:2px;border:1px solid var(--gold-dark);padding:2px 8px;margin-left:0.5rem;">Admin Only</span></h2>
            <p>Provides three views: <strong>Today's Activity</strong> (check-ins/outs today), <strong>Monthly Revenue</strong> (bookings &amp; revenue by month), and <strong>Room Type Revenue</strong> (performance by room category).</p>
        </div>
        <div class="help-section" style="border-bottom:none;margin-bottom:0;padding-bottom:0;">
            <h2><span class="step-num">07</span> Support</h2>
            <p>For technical issues contact IT at <strong>ext. 100</strong> or <strong>it@oceanviewresort.lk</strong>.</p>
        </div>
    </div>
</div>
</body>
</html>

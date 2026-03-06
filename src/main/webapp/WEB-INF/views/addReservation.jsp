<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>New Reservation — Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="main-content">
    <div class="page-header">
        <div><h1>New Reservation</h1><p>Create a guest booking</p></div>
    </div>

    <c:if test="${not empty error}"><div class="alert alert-danger">⚠ &nbsp;${error}</div></c:if>

    <div class="card">
        <div class="card-title"><span>◈</span> Reservation Details</div>
        <form method="post" action="${pageContext.request.contextPath}/reservations" id="resForm" novalidate>
            <div class="form-grid">
                <div class="form-group">
                    <label for="guestName">Guest Name</label>
                    <input type="text" id="guestName" name="guestName" placeholder="Full name"
                           value="${not empty prev_guestName ? prev_guestName : ''}" required>
                    <span class="ferr" id="errName"></span>
                </div>
                <div class="form-group">
                    <label for="contactNumber">Contact Number</label>
                    <input type="text" id="contactNumber" name="contactNumber" placeholder="10-digit number"
                           maxlength="10" value="${not empty prev_contact ? prev_contact : ''}" required>
                    <span class="ferr" id="errContact"></span>
                </div>
                <div class="form-group full-width">
                    <label for="address">Address</label>
                    <input type="text" id="address" name="address" placeholder="Guest address"
                           value="${not empty prev_address ? prev_address : ''}" required>
                    <span class="ferr" id="errAddress"></span>
                </div>
                <div class="form-group">
                    <label for="roomTypeId">Room Type</label>
                    <select id="roomTypeId" name="roomTypeId" required onchange="calcCost()">
                        <option value="">— Select room type —</option>
                        <c:forEach var="rt" items="${roomTypes}">
                            <option value="${rt.id}" data-rate="${rt.ratePerNight}">${rt.typeName} — LKR <c:out value="${rt.ratePerNight}"/> /night</option>
                        </c:forEach>
                    </select>
                    <span class="ferr" id="errRoom"></span>
                </div>
                <div class="form-group">
                    <!-- spacer -->
                </div>
                <div class="form-group">
                    <label for="checkInDate">Check-In Date</label>
                    <input type="date" id="checkInDate" name="checkInDate" required onchange="calcCost()">
                    <span class="ferr" id="errIn"></span>
                </div>
                <div class="form-group">
                    <label for="checkOutDate">Check-Out Date</label>
                    <input type="date" id="checkOutDate" name="checkOutDate" required onchange="calcCost()">
                    <span class="ferr" id="errOut"></span>
                </div>
            </div>

            <div id="costEstimate" style="display:none;margin:1.5rem 0;padding:1.25rem 1.5rem;background:var(--charcoal-2);border:1px solid var(--border);border-left:2px solid var(--gold);">
                <div style="font-family:'Tenor Sans',sans-serif;font-size:0.6rem;letter-spacing:2px;text-transform:uppercase;color:var(--text-muted);margin-bottom:0.5rem;">Estimated Cost</div>
                <div id="costText" style="font-family:'Cormorant Garamond',serif;font-size:1.5rem;color:var(--gold);font-weight:400;"></div>
            </div>

            <div style="display:flex;gap:1rem;margin-top:2rem;">
                <button type="submit" class="btn btn-primary">Confirm Reservation</button>
                <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">Cancel</a>
            </div>
        </form>
    </div>
</div>
<script>
const today = new Date().toISOString().split('T')[0];
document.getElementById('checkInDate').min = today;
document.getElementById('checkOutDate').min = today;

function calcCost() {
    const sel = document.getElementById('roomTypeId');
    const cin = document.getElementById('checkInDate').value;
    const cout = document.getElementById('checkOutDate').value;
    const rate = sel.options[sel.selectedIndex]?.dataset?.rate;
    const box = document.getElementById('costEstimate');
    if (rate && cin && cout) {
        const nights = Math.round((new Date(cout) - new Date(cin)) / 86400000);
        if (nights > 0) {
            const sub = (nights * parseFloat(rate)).toLocaleString('en-LK', {minimumFractionDigits:2});
            const tax = (nights * parseFloat(rate) * 0.10).toLocaleString('en-LK', {minimumFractionDigits:2});
            const total = (nights * parseFloat(rate) * 1.10).toLocaleString('en-LK', {minimumFractionDigits:2});
            document.getElementById('costText').innerHTML =
                nights + ' nights &nbsp;×&nbsp; LKR ' + parseFloat(rate).toLocaleString() +
                ' &nbsp;=&nbsp; <strong>LKR ' + sub + '</strong>' +
                ' &nbsp;+&nbsp; tax LKR ' + tax +
                ' &nbsp;=&nbsp; <span style="color:var(--gold-light)">LKR ' + total + ' total</span>';
            box.style.display='block';
        } else { box.style.display='none'; }
    } else { box.style.display='none'; }
}
</script>
</body>
</html>

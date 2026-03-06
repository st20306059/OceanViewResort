<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ocean View Resort</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="login-wrapper">
    <div class="login-bg-panel">
        <div class="login-bg-text">Ocean<br><em>View</em><br>Resort</div>
    </div>
    <div class="login-panel">
        <div class="login-card">
            <div class="login-logo">
                <div class="logo-mark">
                    <div class="logo-line"></div>
                    <span class="logo-icon">◆</span>
                    <div class="logo-line"></div>
                </div>
                <h1>Ocean View</h1>
                <p class="tagline">Resort &nbsp;·&nbsp; Galle, Sri Lanka</p>
            </div>

            <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-danger">⚠ ${error}</div>
            <% } %>

            <div class="login-divider"><span>Staff Access</span></div>

            <form method="post" action="${pageContext.request.contextPath}/login" id="loginForm" novalidate>
                <div class="form-group" style="margin-bottom:1.25rem;">
                    <label for="username">Username</label>
                    <input type="text" id="username" name="username" placeholder="Enter your username"
                           required autocomplete="username"
                           value="${cookie.lastUser != null ? cookie.lastUser.value : ''}">
                    <span class="ferr" id="errUser"></span>
                </div>
                <div class="form-group" style="margin-bottom:2rem;">
                    <label for="password">Password</label>
                    <input type="password" id="password" name="password"
                           placeholder="Enter your password" required autocomplete="current-password">
                    <span class="ferr" id="errPass"></span>
                </div>
                <button type="submit" class="btn btn-primary" style="width:100%;justify-content:center;">Sign In</button>
            </form>

            <p style="text-align:center;color:var(--text-muted);font-size:0.65rem;margin-top:2rem;font-family:'Tenor Sans',sans-serif;letter-spacing:1.5px;text-transform:uppercase;">
                admin / admin123 &nbsp;·&nbsp; staff / staff123
            </p>
        </div>
    </div>
</div>
<script>
document.getElementById('loginForm').addEventListener('submit', function(e) {
    let ok = true;
    const u = document.getElementById('username');
    const p = document.getElementById('password');
    if (!u.value.trim()) { document.getElementById('errUser').textContent='Username is required'; u.style.borderColor='var(--danger)'; ok=false; }
    else { document.getElementById('errUser').textContent=''; u.style.borderColor=''; }
    if (!p.value) { document.getElementById('errPass').textContent='Password is required'; p.style.borderColor='var(--danger)'; ok=false; }
    else { document.getElementById('errPass').textContent=''; p.style.borderColor=''; }
    if (!ok) e.preventDefault();
});
</script>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>EMS | Login</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">

<style>
/* ===== BODY ===== */
body{
    margin:0;
    font-family:'Segoe UI', sans-serif;
    background: linear-gradient(120deg,#4e73df,#1cc88a);
    min-height:100vh;
    display:flex;
    align-items:center;
    justify-content:center;
}

/* ===== LOGIN CARD ===== */
.login-box{
    background:#fff;
    width:100%;
    max-width:380px;
    padding:35px;
    border-radius:18px;
    box-shadow:0 15px 35px rgba(0,0,0,0.3);
}

/* ===== TITLE ===== */
.login-box h3{
    font-weight:700;
    color:#4e73df;
}

/* ===== INPUT ===== */
.form-control{
    border-radius:12px;
    padding:10px 14px;
}

/* ===== BUTTON ===== */
.btn-login{
    border-radius:30px;
    padding:10px;
    font-weight:600;
}

/* ===== BACK LINK ===== */
.back-link{
    display:inline-flex;
    align-items:center;
    gap:5px;
    color:#6c757d;
    text-decoration:none;
    font-size:14px;
}
.back-link:hover{
    color:#4e73df;
}
</style>
</head>

<body>

<div class="login-box">

    <!-- HEADER -->
    <div class="text-center mb-4">
        <i class="bi bi-shield-lock-fill fs-1 text-success"></i>
        <h3 class="mt-2">EMS Login</h3>
        <p class="text-muted mb-0">Secure system access</p>
    </div>

    <!-- LOGIN FORM -->
    <form action="login" method="post">

        <div class="mb-3">
            <label class="form-label">Username</label>
            <input type="text" name="username"
                   class="form-control"
                   placeholder="Enter username" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Password</label>
            <input type="password" name="password"
                   class="form-control"
                   placeholder="Enter password" required>
        </div>

        <div class="d-grid mt-3">
            <button type="submit" class="btn btn-primary btn-login">
                <i class="bi bi-box-arrow-in-right"></i> Login
            </button>
        </div>

    </form>

    <!-- BACK TO HOME -->
    <div class="text-center mt-4">
        <a href="home.html" class="back-link">
            <i class="bi bi-arrow-left"></i> Back to Home
        </a>
    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

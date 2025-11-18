<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Signin/Signup</title>
    <base href="${pageContext.request.contextPath}/">
    <link rel="stylesheet" href="css/signin.css">
    <link href='https://unpkg.com/boxicons@2.1.4/css/boxicons.min.css' rel='stylesheet'>
</head>
<body>

<div class="container">

    <!-- Welcome Panel -->
    <div class="welcome-panel">
    	<h2 class="welcome-logo">PINK AURA</h2>
	    <h2 class="welcome-title">Welcome Back!</h2>
	    <p class="welcome-text">Sign in to continue</p>
	</div>

    <!-- Login Form -->
<div class="form-box login">
    <h2>Sign In</h2>
    <form action="signin" method="post">
        <input type="hidden" name="action" value="signin">
        <div class="input-box">
            <input type="email" name="email" required>
            <label>Email</label>
            <i class='bx bx-mail-send'></i>
        </div>
        <div class="input-box">
            <input type="password" name="password" required>
            <label>Password</label>
            <i class='bx bxs-lock-alt'></i>
        </div>
        <div class="input-box">
            <button type="submit" class="btn">Sign In</button>
        </div>
        <div class="regi-link">
            <p>Don't have an account ?
                <a href="javascript:void(0)" class="SignUpLink">Sign Up</a>
            </p>
        </div>
    </form>
</div>

<!-- Signup Form -->
<div class="form-box signup">
    <h2>Sign Up</h2>
    <form action="signin" method="post">
        <input type="hidden" name="action" value="signup">
        <div class="input-box">
            <input type="text" name="name" required>
            <label>Name</label>
            <i class='bx bx-user'></i>
        </div>
        <div class="input-box">
            <input type="text" name="phone" required>
            <label>Phone</label>
            <i class='bx bx-phone'></i>
        </div>
        <div class="input-box">
            <input type="email" name="email" required>
            <label>Email</label>
            <i class='bx bx-mail-send'></i>
        </div>
        <div class="input-box">
            <input type="password" name="password" required>
            <label>Password</label>
            <i class='bx bxs-lock-alt'></i>
        </div>
        <div class="input-box">
            <button type="submit" class="btn">Sign Up</button>
        </div>
        <div class="regi-link">
            <p>Already have an account ?
                <a href="javascript:void(0)" class="LoginLink">Sign In</a>
            </p>
        </div>
    </form>
</div>


<script src="js/signin.js"></script>

</body>
</html>

<html>
<head>
<title>User Login</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<div class="navbar">
    <h2>Online Complaint System</h2>
    <div>
        <a href="adminLogin.html">Admin Login</a>
    </div>
</div>

<div class="login-wrapper">

    <div class="side-image left-image"></div>

    <div class="login-card">
        <h2>Welcome</h2>
        <p class="subtitle">Login to manage your complaints</p>

        <form action="userLogin" method="post">
            <input type="email" name="email" placeholder="Email Address" required>
            <input type="password" name="password" placeholder="Password" required>
            <button type="submit">Login</button>
        </form>

        <p class="bottom-text">
            Don't have an account?
            <a href="userSignup.jsp">Signup</a>
        </p>
    </div>

    <div class="side-image right-image"></div>

</div>

<footer>
    &copy; 2026 Online Complaint System | All Rights Reserved
</footer>

</body>
</html>

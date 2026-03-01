<html>
<head>
<title>User Signup</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<div class="navbar">
    <h2>Online Complaint System</h2>
    <div>
        <a href="userLogin.jsp">Login</a>
    </div>
</div>

<div class="center-wrapper">

    <div class="signup-card">

        <h2>Create Account</h2>
        <p class="login-subtext">Register to manage and track your complaints</p>

        <%
        String error = (String) request.getAttribute("errorMessage");
        if(error != null){
        %>
        <p style="color:#ff4d4d; font-size:14px; margin-bottom:15px;">
            <%=error%>
        </p>
        <%
        }
        %>

        <form action="userSignup" method="post" onsubmit="return validateForm()">
            <input type="text" name="name" placeholder="Full Name" required>
            <input type="email" name="email" placeholder="Email Address" required>
            <input type="password" name="password" placeholder="Password" minlength="6" required>
            <input type="password" name="confirmPassword" placeholder="Confirm Password" required>
            <button type="submit">Create Account</button>
        </form>

        <div class="bottom-text">
            Already have an account? 
            <a href="userLogin.jsp">Login</a>
        </div>

    </div>

</div>

<footer>
    © 2026 Online Complaint System | All Rights Reserved
</footer>

<script>
function validateForm() {
    var password = document.getElementById("password").value;
    var confirmPassword = document.getElementById("confirmPassword").value;

    if(password !== confirmPassword){
        alert("Passwords do not match!");
        return false;
    }

    return true;
}
</script>

</body>


</html>

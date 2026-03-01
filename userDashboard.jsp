<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
if(session.getAttribute("user")==null){
    response.sendRedirect("userLogin.jsp");
}
%>

<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">

<title>User Dashboard</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<div class="navbar">
    <h2>Online Complaint System</h2>
    <div>
        <a href="complaint.html">Register</a>
        <a href="track.html">Track</a>
        <a href="userLogin.jsp">Logout</a>
    </div>
</div>

<div class="center-wrapper">

    <div class="signup-card">

        <h2>Welcome, <%=session.getAttribute("user")%> 👋</h2>
        <p class="login-subtext">
            Manage and track your complaints easily
        </p>

        <div class="dashboard-actions">

    <a href="complaint.html" class="action-card">
        <i class="fa-solid fa-pen-to-square icon"></i>
        <h3>Register Complaint</h3>
        <p>Submit a new issue for resolution</p>
    </a>

    <a href="track.html" class="action-card">
        <i class="fa-solid fa-magnifying-glass icon"></i>
        <h3>Track Complaint</h3>
        <p>Check the status of your complaint</p>
    </a>

   <a href="myComplaints" class="action-card"><button>My Complaints</button></a>


</div>


    </div>

</div>

<footer>
    © 2026 Online Complaint System | All Rights Reserved
</footer>

</body>
</html>

<%@ page import="java.util.*" %>

<%
if(session.getAttribute("admin")==null){
    response.sendRedirect("adminLogin.html");
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Resolved Complaints History</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<div class="navbar">
    <h2>Admin Panel</h2>
    <div>
        <a href="dashboard">Dashboard</a>
        <a href="adminLogout">Logout</a>
    </div>
</div>

<div class="center-wrapper">

    <div class="signup-card admin-wide">

        <h2>Resolved Complaints History</h2>
        <p class="login-subtext">
            All successfully resolved complaints are listed below
        </p>

        <br>

        <table class="glass-table">
        <tr>
            <th>ID</th>
            <th>Category</th>
            <th>Status</th>
            <th>Remarks</th>
        </tr>

        <%
        List<List<String>> history =
        (List<List<String>>) request.getAttribute("history");

        if(history != null){
            for(List<String> row : history){
        %>

        <tr>
            <td><%=row.get(0)%></td>
            <td><%=row.get(1)%></td>
	    <td>
<%
String status = row.get(2);
if(status.equals("Resolved")){
%>
    <span class="status-badge resolved"><%=status%></span>
<%
}else{
%>
    <span class="status-badge rejected"><%=status%></span>
<%
}
%>
</td>

            <td><%=row.get(3)%></td>
        </tr>

        <%
            }
        }
        %>

        </table>

        <br><br>
        <a href="dashboard">
            <button>Back to Dashboard</button>
        </a>

    </div>

</div>

<footer>
    © 2026 Online Complaint System | Admin Panel
</footer>

</body>
</html>

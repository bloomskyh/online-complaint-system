<%@ page import="java.util.*" %>

<%
if(session.getAttribute("user")==null){
    response.sendRedirect("userLogin.jsp");
}
%>

<!DOCTYPE html>
<html>
<head>
<title>My Complaints</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<div class="navbar">
    <h2>Online Complaint System</h2>
    <div>
        <a href="complaint.html">Register</a>
        <a href="track.html">Track</a>
        <a href="userDashboard.jsp">Dashboard</a>
        <a href="userLogin.jsp">Logout</a>
    </div>
</div>

<div class="container" style="
background: rgba(255,255,255,0.15);
backdrop-filter: blur(20px);
color:white;">

<h2 style="margin-bottom:20px;">My Complaints</h2>

<table>
<tr>
<th>ID</th>
<th>Category</th>
<th>Status</th>
<th>Remarks</th>
</tr>

<%
List<List<String>> complaints =
(List<List<String>>) request.getAttribute("complaints");

if(complaints != null && !complaints.isEmpty()){

    for(List<String> row : complaints){

        String status = row.get(2);
        String color = "#ffc107";

        if(status.equals("Resolved")){
            color = "#28a745";
        } else if(status.equals("Rejected")){
            color = "#dc3545";
        }
%>

<tr>
<td><%=row.get(0)%></td>
<td><%=row.get(1)%></td>
<td>
<span style="padding:6px 14px;
             border-radius:20px;
             color:white;
             font-size:13px;
             font-weight:500;
             background:<%=color%>;">
<%=status%>
</span>
</td>
<td><%=row.get(3)%></td>
</tr>

<%
    }

} else {
%>

<tr>
<td colspan="4" style="text-align:center; padding:30px;">
<h3>No complaints submitted yet</h3>
</td>
</tr>

<%
}
%>

</table>

</div>

<footer>
© 2026 Online Complaint System | All Rights Reserved
</footer>

</body>
</html>

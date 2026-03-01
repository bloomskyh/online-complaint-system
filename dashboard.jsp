<%@ page import="java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
if(session.getAttribute("admin")==null){
    response.sendRedirect("adminLogin.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
<link rel="stylesheet" href="style.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>

<body>

<div class="navbar">
    <h2>Online Complaint System</h2>
    <div>
        <a href="history">History</a>
        <a href="adminLogout">Logout</a>
    </div>
</div>

<div class="container" style="
background: rgba(255,255,255,0.15);
backdrop-filter: blur(20px);
color: white;">

<h2 style="margin-bottom:20px;">Pending Complaints</h2>

<table>
<tr>
<th>ID</th>
<th>Category</th>
<th>Status</th>
<th>Update</th>
</tr>

<%
List<List<String>> complaints = 
(List<List<String>>) request.getAttribute("complaints");

if(complaints != null && !complaints.isEmpty()){

    for(List<String> row : complaints){

        String status = row.get(2);
        String color = "#ffc107"; // Yellow default

        if(status.equals("Resolved")){
            color = "#28a745"; // Green
        } else if(status.equals("Rejected")){
            color = "#dc3545"; // Red
        }
%>

<tr>
<td><%=row.get(0)%></td>
<td><%=row.get(1)%></td>

<td>
<span style="
    padding:6px 14px;
    border-radius:20px;
    color:white;
    font-size:13px;
    font-weight:500;
    background:<%=color%>;">
<%=status%>
</span>
</td>

<td>
<form action="update" method="post" 
      style="display:flex; gap:10px; align-items:center;">

<input type="hidden" name="id" value="<%=row.get(0)%>">

<select name="status" required>
<option value="Pending">Pending</option>
<option value="In Progress">In Progress</option>
<option value="Resolved">Resolved</option>
<option value="Rejected">Rejected</option>
</select>

<input type="text" name="remarks" 
       placeholder="Remarks" required>

<button type="submit" class="admin-btn">
Update
</button>

</form>
</td>

</tr>

<%
    } // end loop

} else {
%>

<tr>
<td colspan="4" style="text-align:center; padding:40px;">

<div style="
    background: rgba(255,255,255,0.08);
    backdrop-filter: blur(10px);
    padding:30px;
    border-radius:15px;
    color:white;">
    
    <h3>No Pending Complaints</h3>
    <p>All issues are resolved. Great job Admin!</p>

</div>

</td>
</tr>

<%
}
%>

</table>

</div>

<footer>
© 2026 Online Complaint System | Admin Panel
</footer>

</body>
</html>

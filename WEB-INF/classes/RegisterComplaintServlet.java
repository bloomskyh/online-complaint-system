import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

public class RegisterComplaintServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        String category = request.getParameter("category");
        String description = request.getParameter("description");

        if(category == null || category.trim().isEmpty() ||
           description == null || description.trim().isEmpty()) {

            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.println("<script>");
            out.println("alert('All fields are required!');");
            out.println("window.location='complaint.html';");
            out.println("</script>");
            return;
        }

        if(description.length() < 10){
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.println("<script>");
            out.println("alert('Description must be at least 10 characters!');");
            out.println("window.location='complaint.html';");
            out.println("</script>");
            return;
        }

        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            response.sendRedirect("userLogin.jsp");
            return;
        }

        String email = (String) session.getAttribute("user");
        String complaintId = "CMP" + System.currentTimeMillis();

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement psUser = conn.prepareStatement(
            "SELECT user_id FROM users WHERE email=?");
            psUser.setString(1,email);
            ResultSet rsUser = psUser.executeQuery();

            int userId = 0;
            if(rsUser.next()){
                userId = rsUser.getInt("user_id");
            }

            PreparedStatement psCheck = conn.prepareStatement(
            "SELECT * FROM complaints WHERE user_id=? AND category=? AND description=? AND status='Pending'");

            psCheck.setInt(1,userId);
            psCheck.setString(2,category);
            psCheck.setString(3,description);

            ResultSet rsCheck = psCheck.executeQuery();

            if(rsCheck.next()){

                out.println("<script>");
                out.println("alert('Duplicate complaint already submitted!');");
                out.println("window.location='complaint.html';");
                out.println("</script>");

            } else {

                PreparedStatement psInsert = conn.prepareStatement(
                "INSERT INTO complaints(complaint_id,user_id,category,description,status,remarks) VALUES(?,?,?,?,?,?)");

                psInsert.setString(1,complaintId);
                psInsert.setInt(2,userId);
                psInsert.setString(3,category);
                psInsert.setString(4,description);
                psInsert.setString(5,"Pending");
                psInsert.setString(6,"");

                psInsert.executeUpdate();

                out.println("<html>");
                out.println("<head>");
                out.println("<meta charset='UTF-8'>");
                out.println("<title>Complaint Registered</title>");
                out.println("<link rel='stylesheet' href='style.css'>");
                out.println("</head>");
                out.println("<body>");

                out.println("<div class='stars'></div>");

                out.println("<div class='navbar'>");
                out.println("<h2>Online Complaint System</h2>");
                out.println("<div>");
                out.println("<a href='complaint.html'>Register</a>");
                out.println("<a href='track.html'>Track</a>");
                out.println("<a href='userLogout'>Logout</a>");
                out.println("</div>");
                out.println("</div>");

                out.println("<div class='center-wrapper'>");

                out.println("<div class='result-card'>");
                out.println("<h2 style='color:#28a745;'>Complaint Registered Successfully</h2>");
                out.println("<p>Your Complaint ID:</p>");
                out.println("<h3 style='margin:15px 0;'>" + complaintId + "</h3>");
                out.println("<a href='track.html'><button>Track Complaint</button></a>");
                out.println("</div>");

                out.println("</div>");

                out.println("<footer>");
                out.println("© 2026 Online Complaint System | All Rights Reserved");
                out.println("</footer>");

                out.println("</body>");
                out.println("</html>");

                psInsert.close();
            }

            rsUser.close();
            rsCheck.close();
            psUser.close();
            psCheck.close();
            conn.close();

        } catch(Exception e) {
            out.println("<h3 style='color:red;'>Error Occurred</h3>");
        }
    }
}

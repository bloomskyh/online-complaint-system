import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

public class TrackComplaintServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        String id = request.getParameter("complaintId");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement ps = conn.prepareStatement(
            "SELECT category, description, status, remarks FROM Complaints WHERE complaint_id=?");

            ps.setString(1, id);

            ResultSet rs = ps.executeQuery();

            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>");
            out.println("<title>Track Complaint</title>");
            out.println("<link rel='stylesheet' href='style.css'>");
            out.println("</head>");

            out.println("<body>");
            out.println("<div class='stars'></div>");

            out.println("<div class='navbar'>");
            out.println("<h2>Online Complaint System</h2>");
            out.println("<div>");
            out.println("<a href='complaint.html'>Register</a>");
            out.println("<a href='track.html'>Track</a>");
            out.println("<a href='userLogin.jsp'>Logout</a>");
            out.println("</div>");
            out.println("</div>");

            out.println("<div class='center-wrapper'>");

            if(rs.next()) {

                String status = rs.getString("status");

                out.println("<div class='result-card'>");
                out.println("<h2>Complaint Details</h2>");

                out.println("<p><strong>ID:</strong> " + id + "</p>");
                out.println("<p><strong>Category:</strong> " + rs.getString("category") + "</p>");
                out.println("<p><strong>Description:</strong> " + rs.getString("description") + "</p>");

                if(status.equalsIgnoreCase("Resolved")){
                    out.println("<span class='badge resolved'>Resolved</span>");
                }
                else if(status.equalsIgnoreCase("Pending")){
                    out.println("<span class='badge pending'>Pending</span>");
                }
                else{
                    out.println("<span class='badge rejected'>Rejected</span>");
                }

                out.println("<p style='margin-top:15px;'><strong>Remarks:</strong> " 
                            + rs.getString("remarks") + "</p>");

                out.println("</div>");

            } else {

                out.println("<div class='result-card'>");
                out.println("<h2 style='color:#ff4d4d;'>Complaint Not Found</h2>");
                out.println("<p>Please check your Complaint ID and try again.</p>");
                out.println("</div>");
            }

            out.println("</div>");

            out.println("<footer>");
            out.println("© 2026 Online Complaint System | All Rights Reserved");
            out.println("</footer>");

            out.println("</body>");
            out.println("</html>");

            rs.close();
            ps.close();
            conn.close();

        } catch(Exception e) {
            out.println("<h3 style='color:red;'>Error Occurred</h3>");
        }
    }
}

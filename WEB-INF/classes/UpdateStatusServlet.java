import java.io.*;
import java.util.Enumeration;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

public class UpdateStatusServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        String id = request.getParameter("id");
        String status = request.getParameter("status");
        String remarks = request.getParameter("remarks");

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement ps = conn.prepareStatement(
            "UPDATE Complaints SET status=?, remarks=? WHERE complaint_id=?");

            ps.setString(1,status);
            ps.setString(2,remarks);
            ps.setString(3,id);

            ps.executeUpdate();

            response.sendRedirect("dashboard");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

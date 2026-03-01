import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;
import java.util.*;

public class UserComplaintsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            response.sendRedirect("userLogin.jsp");
            return;
        }

        String email = (String) session.getAttribute("user");

        List<List<String>> complaints = new ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement psUser = conn.prepareStatement(
            "SELECT user_id FROM users WHERE email=?");
            psUser.setString(1, email);

            ResultSet rsUser = psUser.executeQuery();

            int userId = 0;
            if(rsUser.next()){
                userId = rsUser.getInt("user_id");
            }

            PreparedStatement ps = conn.prepareStatement(
            "SELECT complaint_id, category, status, remarks FROM complaints WHERE user_id=? ORDER BY created_at DESC");

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                List<String> row = new ArrayList<>();
                row.add(rs.getString("complaint_id"));
                row.add(rs.getString("category"));
                row.add(rs.getString("status"));
                row.add(rs.getString("remarks"));
                complaints.add(row);
            }

            request.setAttribute("complaints", complaints);

            RequestDispatcher rd =
            request.getRequestDispatcher("myComplaints.jsp");
            rd.forward(request, response);

            rs.close();
            ps.close();
            rsUser.close();
            psUser.close();
            conn.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

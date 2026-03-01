import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;
import java.util.*;

public class AdminHistoryServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        List<List<String>> complaints = new ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery(
            "SELECT * FROM complaints WHERE status='Resolved' OR status='Rejected'");

            while(rs.next()){
                List<String> row = new ArrayList<>();
                row.add(rs.getString("complaint_id"));
                row.add(rs.getString("category"));
                row.add(rs.getString("status"));
                row.add(rs.getString("remarks"));
                complaints.add(row);
            }

            request.setAttribute("history", complaints);

            RequestDispatcher rd =
            request.getRequestDispatcher("adminHistory.jsp");
            rd.forward(request,response);

            rs.close();
            st.close();
            conn.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}



import java.io.*;
import java.util.Enumeration;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

public class AdminLoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement ps = conn.prepareStatement(
            "SELECT * FROM Admin WHERE username=? AND password=?");

            ps.setString(1,username);
            ps.setString(2,password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                HttpSession session = request.getSession();
                session.setAttribute("admin", username);
                response.sendRedirect("dashboard");
            } else {
                response.setContentType("text/html");
PrintWriter out = response.getWriter();

out.println("<script>");
out.println("alert('Invalid Username or Password!');");
out.println("window.location='adminLogin.html';");
out.println("</script>");

            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}

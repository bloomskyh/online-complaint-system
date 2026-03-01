import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

public class UserSignupServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if(name == null || name.trim().isEmpty() ||
           email == null || email.trim().isEmpty() ||
           password == null || password.trim().isEmpty() ||
           confirmPassword == null || confirmPassword.trim().isEmpty()) {

            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<script>");
            out.println("alert('All fields are mandatory!');");
            out.println("window.location='userSignup.jsp';");
            out.println("</script>");
            return;
        }

        if(!password.equals(confirmPassword)) {
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<script>");
            out.println("alert('Passwords do not match!');");
            out.println("window.location='userSignup.jsp';");
            out.println("</script>");
            return;
        }

        if(password.length() < 6) {
    response.setContentType("text/html");
    PrintWriter out = response.getWriter();
    out.println("<script>");
    out.println("alert('Password must be at least 6 characters long!');");
    out.println("window.location='userSignup.jsp';");
    out.println("</script>");
    return;
}

if(!password.matches(".*[A-Z].*") ||
   !password.matches(".*[0-9].*") ||
   !password.matches(".*[!@#$%^&*()].*")) {

    response.setContentType("text/html");
    PrintWriter out = response.getWriter();
    out.println("<script>");
    out.println("alert('Password must contain at least 1 uppercase letter, 1 digit, and 1 special character!');");
    out.println("window.location='userSignup.jsp';");
    out.println("</script>");
    return;
}


        try {
            Connection conn = DBConnection.getConnection();

            PreparedStatement checkUser = conn.prepareStatement(
            "SELECT * FROM users WHERE email=?");
            checkUser.setString(1, email);

            ResultSet rs = checkUser.executeQuery();

            if(rs.next()) {
                response.setContentType("text/html");
                PrintWriter out = response.getWriter();
                out.println("<script>");
                out.println("alert('Email already registered!');");
                out.println("window.location='userSignup.jsp';");
                out.println("</script>");
                rs.close();
                checkUser.close();
                conn.close();
                return;
            }

            rs.close();
            checkUser.close();

            PreparedStatement ps = conn.prepareStatement(
            "INSERT INTO users(name,email,password) VALUES(?,?,?)");

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);

            ps.executeUpdate();

            ps.close();
            conn.close();

            response.sendRedirect("userLogin.jsp");

        } catch(Exception e) {
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<script>");
            out.println("alert('Something went wrong! Please try again.');");
            out.println("window.location='userSignup.jsp';");
            out.println("</script>");
        }
    }
}

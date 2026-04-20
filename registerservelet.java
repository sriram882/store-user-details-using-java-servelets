import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class RegisterServlet extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/test", "root", "password");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO register VALUES (?, ?)");

            ps.setString(1, user);
            ps.setString(2, pass);

            int i = ps.executeUpdate();

            if (i > 0) {
                out.println("<h2>Registration Successful</h2>");
            } else {
                out.println("<h2>Registration Failed</h2>");
            }

        } catch (Exception e) {
            out.println("Error");
        }
    }
}
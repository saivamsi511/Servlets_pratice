import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	Connection con = null;
	PreparedStatement ps  = null;
	String url = "jdbc:mysql://localhost:3306/register";
	String user = "root";
	String pass = "vamsi";
	String query = "select * from userdetails where username = ? and password = ?";
	String dpath = "com.mysql.cj.jdbc.Driver";
	ResultSet rs = null;
	PrintWriter pw = null;
	public void init() {
		try {
			Class.forName(dpath);
			con = DriverManager.getConnection(url,user,pass);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void service(HttpServletRequest req, HttpServletResponse res) {
		try {
			ps = con.prepareStatement(query);

			String name = req.getParameter("un");
			String pass = req.getParameter("up");

			ps.setString(1, name);
			ps.setString(2, pass);

			rs = ps.executeQuery();
			pw = res.getWriter(); 
			
			if (rs.next()) {
				res.sendRedirect("/UserRegistrationServlets/home.html");
			} else {
				res.sendRedirect("/UserRegistrationServlets/registration.html");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void destroy() {
		try {
			con.close();
			ps.close();
			pw.close();
			rs.close();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}

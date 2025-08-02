

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class register
 */
@WebServlet("/register")
public class register extends HttpServlet {
	Connection con = null;
	PreparedStatement ps = null;
	String dpath = "jdbc:mysql://localhost:3306/register";
	String user = "root";
	String pass = "vamsi";
	String url = "com.mysql.cj.jdbc.Driver";
	String query = "insert into userdetails values(?,?,?,?,?)";
	public void init() {
		try {
			Class.forName(url);
			con = DriverManager.getConnection(dpath,user,pass);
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
			String age = req.getParameter("ua");
			String email = req.getParameter("ue");
			String phone = req.getParameter("uph");
			
			ps.setString(1, name);
			ps.setString(2, pass);
			ps.setInt(3, Integer.parseInt(age));
			ps.setString(4, email);
			ps.setString(5, phone);
			
			int rows = ps.executeUpdate();
			if(rows == 1) {
				res.sendRedirect("/UserRegistrationServlets/login.html");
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

		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}



import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class GetServlet
 */
@WebServlet("/GetServlet")
public class GetServlet extends HttpServlet {  
	String url = "jdbc:mysql://localhost:3306/getpostmethod";
	String user = "root";
	String pass = "vamsi";
	
	Connection con = null;
	PreparedStatement ps = null;
	ResultSet rs = null;
	PrintWriter pw = null;
	String dpath = "com.mysql.cj.jdbc.Driver";
	String query = "Select * from users where id=?";
	
	public void init() {
		try {
			Class.forName(dpath);
			con = DriverManager.getConnection(url, user, pass);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response){
		try {
			pw = response.getWriter();
			ps = con.prepareStatement(query);
			String name = request.getParameter("id");
			ps.setString(1, name);
			
			rs = ps.executeQuery();
			if(rs.next()) {
				int id = rs.getInt(1);
				String na = rs.getString(2);
				int marks = rs.getInt(3);
				
				pw.println("<!DOCTYPE html>");
				pw.println("<head>");
				pw.println("<title>Get Request..</title>");
				pw.println("<html>");
				pw.println("<body>");
				pw.println("<table border>");
				pw.println("<tr><th>ID</th><th>Name</th><th>Marks</th></tr>");
				pw.println("<tr><td>" + id + "</td><td>" + na + "</td><td>" + marks + "</td></td>");
				pw.println("</table>");
			}
			else {
				response.sendRedirect("invalid.html");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void destroy() {
		try {
			con.close();
			ps.close();
			pw.close();
			rs.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}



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
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class GetServlet
 */
@WebServlet("/GetServlet")
public class GetServlet extends HttpServlet {
	String url = "jdbc:mysql://localhost:3306/servletchaining";
	String user = "root";
	String pass = "vamsi";
	
	Connection con = null;
	PreparedStatement ps = null;
	ResultSet rs = null;
	PrintWriter pw = null;
	String dpath = "com.mysql.cj.jdbc.Driver";
	String query = "Select * from student where id=?";
	
	public void init() {
		try {
			Class.forName(dpath);
			con = DriverManager.getConnection(url, user, pass);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void service(HttpServletRequest req,HttpServletResponse res) {
		try {
			pw = res.getWriter();
			ps = con.prepareStatement(query);
			String id = req.getParameter("id");
			
			ps.setInt(1, Integer.parseInt(id));
			rs = ps.executeQuery();
			
			if(rs.next()) {
				int idd = rs.getInt(1);
				String name = rs.getString(2);
				int marks1 = rs.getInt(3);
				int marks2 = rs.getInt(4);
				int marks3 = rs.getInt(5);
				pw.println("<!DOCTYPE html>");
				pw.println("<head>");
				pw.println("<title>Get Request..</title>");
				pw.println("<html>");
				pw.println("<body>");
				pw.println("<table border>");
				pw.println("<tr><th>ID</th><th>Name</th><th>Marks</th><th>Marks2</th><th>Marks3</th></tr>");
				HttpSession session = req.getSession(true);
				session.setAttribute("m1", marks1);
				session.setAttribute("m2", marks2);
				session.setAttribute("m3", marks3);
				pw.println("<tr><td>" + idd + "</td><td>" + name + "</td><td>" + marks1 + "</td><td>" + marks2 + "</td><td>" + marks3 +"</td><td></tr>");
				pw.println("</table>");
				
				req.getServletContext().getRequestDispatcher("/printPercentage").include(req, res);
			} else {
				res.sendRedirect("invalid.html");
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

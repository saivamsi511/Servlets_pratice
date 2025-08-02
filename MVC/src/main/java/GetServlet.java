

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.DriverManager;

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
	PrintWriter pw = null;
	HttpSession session = null;
	Student std;
	
	public void init() {
		try {
			std = new Student();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void service(HttpServletRequest req,HttpServletResponse res) {
		try {
			pw = res.getWriter();
			String id = req.getParameter("id");
			std.getData(Integer.parseInt(id));
			int idd = std.getId();
			String name = std.getName();
			int marks1 = std.getMarks1();
			int marks2 = std.getMarks2();
			int marks3 = std.getMarks3();
			
			session = req.getSession(true);
			session.setAttribute("marks1", marks1);
			session.setAttribute("marks2", marks2);
			session.setAttribute("marks3", marks3);
			
			pw.println("<!DOCTYPE html>");
			pw.println("<head>");
			pw.println("<title>Get Request..</title>");
			pw.println("<html>");
			pw.println("<body>");
			pw.println("<table border>");
			pw.println("<tr><th>ID</th><th>Name</th><th>Marks</th><th>Marks2</th><th>Marks3</th></tr>");
			pw.println("<tr><td>" + idd + "</td><td>" + name + "</td><td>" + marks1 + "</td><td>" + marks2 + "</td><td>" + marks3 +"</td><td></tr>");
			pw.println("</table>");
			
			req.getServletContext().getRequestDispatcher("/printPercentage").include(req, res);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void destroy() {
		try {
			pw.close();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}

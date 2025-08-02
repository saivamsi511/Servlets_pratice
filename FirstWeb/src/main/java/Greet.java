

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Greet
 */
@WebServlet("/Greet")
public class Greet extends HttpServlet {
	public void service(HttpServletRequest req,HttpServletResponse res) {
		try {
			PrintWriter pw = res.getWriter();
			pw.println("<!DOCTYPE HTML>");
			pw.println("<HTML>");
			pw.println("<HEAD>");
			pw.println("<TITLE> GREETING </TITLE>");
			pw.println("</HEAD>");
			pw.println("<BODY>");
			pw.println("<H1 style = color:red> HELLO WORLD.... </H1>");
			pw.println("</BODY>");
			pw.println("</HTML>");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}

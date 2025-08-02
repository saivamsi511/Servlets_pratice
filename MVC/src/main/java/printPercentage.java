

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class printPercentage
 */
@WebServlet("/printPercentage")
public class printPercentage extends HttpServlet {
	public void service(HttpServletRequest req, HttpServletResponse res) {
		try {
			PrintWriter pw = res.getWriter();
			HttpSession session = req.getSession();
			int m1 = (int) session.getAttribute("marks1");
			int m2 = (int) session.getAttribute("marks2");
			int m3 = (int) session.getAttribute("marks3");
			
			float percentage = ((float) (m1+ m2 + m3)/300) * 100;
			pw.println("Percentage of the Student is: " + percentage);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}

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
			res.sendRedirect("/SecondServletproject/greeting.html");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}

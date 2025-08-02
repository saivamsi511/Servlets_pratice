

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class sample
 */
@WebServlet("/sample")
public class sample extends HttpServlet {
	public void init() {
		System.out.println("Init executed ......");
	}
	
	public void service(HttpServletRequest req,HttpServletResponse res) {
		System.out.println("service executed........");
	}
	
	public void destroy() {
		System.out.println("Destroy executed....");
	}

}

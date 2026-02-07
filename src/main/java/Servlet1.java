

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Servlet1")
public class Servlet1 extends HttpServlet {
	
	protected void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
	
		RequestDispatcher dr = request.getRequestDispatcher("/Servlet2");
		dr.include(request, response);
		
		PrintWriter writer1=response.getWriter();
		writer1.println("First Servlet Response got triggered");
		writer1.close();
		System.out.println("Control is in first servlet");
		
		
		//  Forward Method request Dispatch
//		RequestDispatcher rs = request.getRequestDispatcher("Servlet2");
//		
//		System.out.println("Control is in first servlett");
//		
//		rs.forward(request, response);
		
		
		
	}

}



import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/Test3")
public class Test3 extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		
		PrintWriter out=response.getWriter();
		
		HttpSession hs=request.getSession();
		String Uname=(String) hs.getAttribute("Uname");
		String Upass=(String) hs.getAttribute("Upass");
		
		
//	    String Uname=request.getParameter();
//	    String Upass=request.getParameter("Upass");
		
	    
	    out.print(" Welcome to Test3:- "+Uname);
		 out.print(" "+Upass);
		
		 
		
	}

}

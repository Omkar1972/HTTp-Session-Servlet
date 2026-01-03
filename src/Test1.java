import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Test1  extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		  resp.setContentType("text/html");
		  
		  PrintWriter out=resp.getWriter();
		  
		  String Uname=req.getParameter("Uname");
		  String Upass=req.getParameter("Upass");
		  
		  out.print(" Welcome to Test1:- "+Uname);
		  out.print(" "+Upass);
		  
		  HttpSession hs=req.getSession();
		  
		  hs.setAttribute("Uname",Uname);
		  hs.setAttribute("Upass",Upass);
		 
		  
		  out.print("<a href='Test2'>Link</a>");
		  
		  out.close();
		  
		  
		  
		 
		
		
		
	}

}

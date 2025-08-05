package ahaar.in.Controller;

import java.io.IOException;
import java.io.PrintWriter;

import ahaar.in.DAOimpl.UserImpl;
import ahaar.in.Models.UserPojo;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignUp extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String email = request.getParameter("email");
		String phonenumber = request.getParameter("phonenumber");
		String role = request.getParameter("role");
		String address = request.getParameter("address");
		
		UserPojo user = new UserPojo(username,password,email,phonenumber,role,address);
		
		UserImpl userImpl = new UserImpl();
		
		int value = userImpl.addUser(user);
		
		PrintWriter out = response.getWriter();		
		
		response.setContentType("text/html");
		
		if(value==1) {
			
			out.println("<h3 style='color:green;'>your Signin was successful</h3>");
			out.println("your Please Login");
			
			RequestDispatcher re = request.getRequestDispatcher("login.html");
			re.include(request, response);
			
		}
		else if(value == 0) {
			out.println("Please enter the valid phone number are email");
			
		}
		else if(value !=1){
			out.println("<p style='color:red;'>your account is already exist.</p>");
			out.println("Please login");
			RequestDispatcher re = request.getRequestDispatcher("login.html");
			re.forward(request, response);	
			
		}
		
	}

}

package ahaar.in.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet("/login")
public class Login extends HttpServlet {
	
	private static final String URL = "jdbc:mysql://localhost:3306/ahaar";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "Gireesh@897838";
	private static final String SELECT = "SELECT `password` FROM `user` WHERE `username`= ?";
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	    String userName = request.getParameter("username");
	    String password = request.getParameter("password");

	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection con = DriverManager.getConnection(URL, USERNAME, PASSWORD);

	        PreparedStatement pmt = con.prepareStatement(SELECT);
	        pmt.setString(1, userName);

	        ResultSet set = pmt.executeQuery();
	        
	        response.setContentType("text/html");
	        
	        PrintWriter out = response.getWriter();

	        if (set.next()) {
	            String dbPassword = set.getString("password");

	            if (dbPassword.equals(password)) {
	                out.println("<h3 style='color:green;'>Login successful!</h3>");
	                
	            } else {
	                out.println("<h3 style='color:red;'>Username or password is incorrect</h3>");
	                RequestDispatcher rd = request.getRequestDispatcher("login.html");
	                rd.include(request, response);
	            }

	        } else {
	            out.println("<h3 style='color:red;'>Your login failed ?</h3>");
	            out.println("Please SignUp");
	            RequestDispatcher rd = request.getRequestDispatcher("signup.html");
	            rd.include(request, response);
	        }

	    } catch (ClassNotFoundException | SQLException e) {
	        e.printStackTrace();
	    }
	}


}

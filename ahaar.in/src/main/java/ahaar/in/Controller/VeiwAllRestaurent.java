package ahaar.in.Controller;

import java.io.IOException;
import java.util.List;

import ahaar.in.DAOimpl.RestaurentImpl;
import ahaar.in.Models.RestaurentPojo;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewAllrestaurents")
public class VeiwAllRestaurent extends HttpServlet {
	


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		RestaurentImpl restaurent = new RestaurentImpl();
		
		List<RestaurentPojo> allRestaurents = restaurent.getAllrestaurents();
		
		request.setAttribute("list", allRestaurents);
		
		RequestDispatcher re = request.getRequestDispatcher("restaurent.jsp");
		re.forward(request, response);
		
		
	}

}

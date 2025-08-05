package ahaar.in.DAO;

import java.util.List;

import ahaar.in.Models.OrdersPojo;

public interface OrdersDAO {
	
	
int addorder(OrdersPojo order);
	
	int Updateorder(OrdersPojo order);
	
	int deleteorder(int id);
	
	OrdersPojo getorder(int id);  // it gives the one single user total details that's why we use the UserPojo type
	
	List<OrdersPojo> getAllorders();

}

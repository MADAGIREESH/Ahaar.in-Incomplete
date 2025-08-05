package ahaar.in.DAO;


import java.util.List;

import ahaar.in.Models.OrderItemPojo;

public interface OrderItemDAO {
	
	
	int OrderItem(OrderItemPojo orderItem);
	
	int UpdateOrderItem(OrderItemPojo orderItem);
	
	int deleteOrderItem(int id);
	
	OrderItemPojo getOrderItem(int id);  // it gives the one single user total details that's why we use the UserPojo type
	
	List<OrderItemPojo> getAllOrderItems();

}

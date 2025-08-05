package ahaar.in.Models;

public class OrderItemPojo {
	private int OrderItemId;
	private int OrderId;
	private int MenuId;
	private int Quantity;
	private float TotalPrice;

	
	public OrderItemPojo(int orderItemId, int orderId, int menuId, int quantity, float totalPrice) {
		OrderItemId = orderItemId;
		OrderId = orderId;
		MenuId = menuId;
		Quantity = quantity;
		TotalPrice = totalPrice;
	}


	public int getOrderItemId() {
		return OrderItemId;
	}


	public void setOrderItemId(int orderItemId) {
		OrderItemId = orderItemId;
	}


	public int getOrderId() {
		return OrderId;
	}


	public void setOrderId(int orderId) {
		OrderId = orderId;
	}


	public int getMenuId() {
		return MenuId;
	}


	public void setMenuId(int menuId) {
		MenuId = menuId;
	}


	public int getQuantity() {
		return Quantity;
	}


	public void setQuantity(int quantity) {
		Quantity = quantity;
	}


	public float getTotalPrice() {
		return TotalPrice;
	}


	public void setTotalPrice(float totalPrice) {
		TotalPrice = totalPrice;
	}


	@Override
	public String toString() {
		return "OderItemPojo [OrderItemId=" + OrderItemId + ", OrderId=" + OrderId + ", MenuId=" + MenuId
				+ ", Quantity=" + Quantity + ", TotalPrice=" + TotalPrice + "]";
	}
	
	

}

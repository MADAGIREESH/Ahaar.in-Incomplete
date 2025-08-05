package ahaar.in.Models;

import java.sql.Timestamp;

public class OrdersPojo {
	
	private int OrderId;
	private int UserId;
	private int RestaurentId;
	private Timestamp OrderDate;
	private float TotalAmount;
	private String Status;
	private String PaymentMode;
	
	
	
	public OrdersPojo() {
	}

	
	public OrdersPojo(int orderId, int userId, int restaurentId, float totalAmount, String status, String paymentMode) {
		OrderId = orderId;
		UserId = userId;
		RestaurentId = restaurentId;
		TotalAmount = totalAmount;
		Status = status;
		PaymentMode = paymentMode;
	}

	public OrdersPojo(int orderId, int userId, int restaurentId, Timestamp orderDate, float totalAmount, String status,
			String paymentMode) {
		OrderId = orderId;
		UserId = userId;
		RestaurentId = restaurentId;
		OrderDate = orderDate;
		TotalAmount = totalAmount;
		Status = status;
		PaymentMode = paymentMode;
	}

	public int getOrderId() {
		return OrderId;
	}

	public void setOrderId(int orderId) {
		OrderId = orderId;
	}

	public int getUserId() {
		return UserId;
	}

	public void setUserId(int userId) {
		UserId = userId;
	}

	public int getRestaurentId() {
		return RestaurentId;
	}

	public void setRestaurentId(int restaurentId) {
		RestaurentId = restaurentId;
	}

	public Timestamp getOrderDate() {
		return OrderDate;
	}

	public void setOrderDate(Timestamp orderDate) {
		OrderDate = orderDate;
	}

	public float getTotalAmount() {
		return TotalAmount;
	}

	public void setTotalAmount(float totalAmount) {
		TotalAmount = totalAmount;
	}

	public String getStatus() {
		return Status;
	}

	public void setStatus(String status) {
		Status = status;
	}

	public String getPaymentMode() {
		return PaymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		PaymentMode = paymentMode;
	}

	@Override
	public String toString() {
		return "OrdersPojo [OrderId=" + OrderId + ", UserId=" + UserId + ", RestaurentId=" + RestaurentId
				+ ", OrderDate=" + OrderDate + ", TotalAmount=" + TotalAmount + ", Status=" + Status + ", PaymentMode="
				+ PaymentMode + "]";
	}
	
	

}

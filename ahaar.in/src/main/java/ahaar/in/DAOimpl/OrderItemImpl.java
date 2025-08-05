package ahaar.in.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ahaar.in.DAO.OrderItemDAO;
import ahaar.in.Models.OrderItemPojo;
import ahaar.in.jdbcConnections.Connections;

public class OrderItemImpl implements OrderItemDAO{

	private static final String INSERT_QUERY = "INSERT INTO `orderitems` (`OrderItemId`,`OrderId`,`MenuId`,`Quantity`,`TotalPrice`)VALUES(?, ?, ?, ?, ?)";
	private static final String UPDATE_QUERY = "UPDATE `orderitems` SET `Quantity`=? WHERE OrderItemId=?" ;
	private static final String DELETE_QUERY = "DELETE FROM `orderitems` WHERE `OrderItemId`=?";
	private static final String SELECTALL_QUERY = "SELECT * FROM `orderitems`";
	private static final String SELECT_QUERY = "SELECT * FROM `orderitems` WHERE `OrderItemId`=?";

	@Override
	public int OrderItem(OrderItemPojo orderItem) {

		Connection con = Connections.getConnection();
		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(INSERT_QUERY);


			pmt.setInt(1, orderItem.getOrderItemId());
			pmt.setInt(2, orderItem.getOrderId());
			pmt.setInt(3, orderItem.getMenuId());
			pmt.setInt(4, orderItem.getQuantity());
			pmt.setFloat(5, orderItem.getTotalPrice());

			a = pmt.executeUpdate();



		} catch (SQLException e) {
			e.printStackTrace();
		}
		return a;
	}

	@Override
	public int UpdateOrderItem(OrderItemPojo orderItem) {

		Connection con = Connections.getConnection();
		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(UPDATE_QUERY);

			pmt.setInt(1, orderItem.getQuantity());
			pmt.setInt(2, orderItem.getOrderItemId());

			a = pmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}


		return a;
	}

	@Override
	public int deleteOrderItem(int id) {

		Connection con = Connections.getConnection();
		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(DELETE_QUERY);

			pmt.setInt(1,id);
			a = pmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return a;
	}

	@Override
	public List<OrderItemPojo> getAllOrderItems() {

		List<OrderItemPojo> list = new ArrayList<>();
		OrderItemPojo orderItem;

		Connection con = Connections.getConnection();

		try {
			PreparedStatement pmt = con.prepareStatement(SELECTALL_QUERY);

			ResultSet res = pmt.executeQuery();

			while(res.next()) {
				int OrderItemId = res.getInt("OrderItemId");
				int OrderId = res.getInt("OrderId");
				int MenuId = res.getInt("MenuId");
				int Quantity = res.getInt("Quantity");
				float TotalPrice = res.getFloat("TotalPrice");

				orderItem = new OrderItemPojo(OrderItemId,OrderId,MenuId,Quantity,TotalPrice);

				list.add(orderItem);
			}


		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public OrderItemPojo getOrderItem(int id) {
		
		
		OrderItemPojo orderItem = null;

		Connection con = Connections.getConnection();

		try {
			PreparedStatement pmt = con.prepareStatement(SELECT_QUERY);
			pmt.setInt(1, id);

			ResultSet res = pmt.executeQuery();

			while(res.next()) {
				int OrderItemId = res.getInt("OrderItemId");
				int OrderId = res.getInt("OrderId");
				int MenuId = res.getInt("MenuId");
				int Quantity = res.getInt("Quantity");
				float TotalPrice = res.getFloat("TotalPrice");

				orderItem = new OrderItemPojo(OrderItemId,OrderId,MenuId,Quantity,TotalPrice);

			}


		} catch (SQLException e) {
			e.printStackTrace();
		}
		return orderItem;
	}
}

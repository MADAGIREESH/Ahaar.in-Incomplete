package ahaar.in.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import ahaar.in.DAO.OrdersDAO;
import ahaar.in.Models.OrdersPojo;
import ahaar.in.jdbcConnections.Connections;

public class OrdersImpl implements OrdersDAO{

	private static final String INSERT_QUERY = "INSERT INTO `orders`(`OrderId`,`UserId`,`RestaurentId`,`OrderDate`,`TotalAmount`,`Status`,`PaymentMode`) VALUES (?, ?, ?, ?, ?, ?, ?)";
	private static final String UPDATE_QUERY = "UPDATE `orders` SET `PaymentMode`=? WHERE `OrderId`=?";
	private static final String DELETE_QUERY = "DELETE FROM `orders` WHERE `OrderId`=?";
	private static final String SELECTALL_QUERY = "SELECT * FROM `orders`";
	private static final String SELECT_QUERY = "SELECT * FROM `orders` WHERE `OrderId`=?";


	@Override
	public int addorder(OrdersPojo order) {

		Connection con = Connections.getConnection();
		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(INSERT_QUERY);
			pmt.setInt(1,order.getOrderId());
			pmt.setInt(2,order.getUserId());
			pmt.setInt(3,order.getRestaurentId());
			pmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
			pmt.setFloat(5, order.getTotalAmount());
			pmt.setString(6, order.getStatus());
			pmt.setString(7, order.getPaymentMode());


			a = pmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return a;
	}




	@Override
	public int Updateorder(OrdersPojo order) {

		Connection con = Connections.getConnection();
		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(UPDATE_QUERY);
			pmt.setString(1,order.getPaymentMode());
			pmt.setInt(2,order.getOrderId());

			a = pmt.executeUpdate();	


		} catch (SQLException e) {
			e.printStackTrace();
		}

		return a;
	}




	@Override
	public int deleteorder(int id) {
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
	public List<OrdersPojo> getAllorders() {
		List<OrdersPojo> list = new ArrayList<>();

		OrdersPojo order;

		Connection con = Connections.getConnection();

		try {
			PreparedStatement pmt = con.prepareStatement(SELECTALL_QUERY);

			ResultSet res = pmt.executeQuery();

			while(res.next()) {

				int OrderId = res.getInt("OrderId");
				int UserId = res.getInt("UserId");
				int RestaurentId = res.getInt("RestaurentId");
				Timestamp OrderDate = res.getTimestamp("OrderDate");
				float TotalAmount = res.getFloat("TotalAmount");
				String Status = res.getString("Status");
				String PaymentMode = res.getString("PaymentMode");

				order= new OrdersPojo(OrderId,UserId,RestaurentId,OrderDate,TotalAmount,Status,PaymentMode);

				list.add(order);

			}


		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}






	@Override
	public OrdersPojo getorder(int id) {

		OrdersPojo order=null;
		
		
		Connection con = Connections.getConnection();

		try {
			PreparedStatement pmt = con.prepareStatement(SELECT_QUERY);
			
			pmt.setInt(1, id);

			ResultSet res = pmt.executeQuery();

			while(res.next()) {

				int OrderId = res.getInt("OrderId");
				int UserId = res.getInt("UserId");
				int RestaurentId = res.getInt("RestaurentId");
				Timestamp OrderDate = res.getTimestamp("OrderDate");
				float TotalAmount = res.getFloat("TotalAmount");
				String Status = res.getString("Status");
				String PaymentMode = res.getString("PaymentMode");

				order= new OrdersPojo(OrderId,UserId,RestaurentId,OrderDate,TotalAmount,Status,PaymentMode);


			}


		} catch (SQLException e) {
			e.printStackTrace();
		}

		return order;
	}

}

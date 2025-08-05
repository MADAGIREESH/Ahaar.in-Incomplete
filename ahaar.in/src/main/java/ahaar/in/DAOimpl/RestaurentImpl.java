package ahaar.in.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ahaar.in.DAO.RestaurentDAO;
import ahaar.in.Models.RestaurentPojo;
import ahaar.in.jdbcConnections.Connections;

public class RestaurentImpl implements RestaurentDAO{





	private static final String INSERT_QUERY = "INSERT into `restaurent` (`RestaurentId`,`RestaurentName`,`Phone`,`Rating`,`CusineType`,`IsActive`,`Eta`,`UserId`,`ImagePath`) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
	private static final String UPDATE_QUERY = "UPDATE `restaurent` SET `RestaurentName`=?, `Phone`=?, `Rating`=?, `CusineType`=?, `Eta`=? WHERE `RestaurentId`=?";
	private static final String DELETE_QUERY = "DELETE FROM `restaurent` WHERE `RestaurentId`=?";
	private static final String SELECTALL_QUERY = "SELECT * FROM `restaurent`";
	private static final String SELECT_QUERY = "SELECT * FROM `restaurent` WHERE `RestaurentId`=?";

	@Override
	public int addrestaurent(RestaurentPojo restaurent) {

		Connection con = Connections.getConnection();
		int a=0;
		try {
			PreparedStatement pmt = con.prepareStatement(INSERT_QUERY);

			pmt.setInt(1,restaurent.getRestaurentId());
			pmt.setString(2,restaurent.getRestaurentName());
			pmt.setString(3,restaurent.getPhone());
			pmt.setInt(4,restaurent.getRating());
			pmt.setString(5,restaurent.getCusineType());
			pmt.setBoolean(6,restaurent.getIsActive());
			pmt.setString(7,restaurent.getEta());
			pmt.setString(8,restaurent.getImagePath());
			pmt.setInt(9,restaurent.getUserId());

			a = pmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return a;
	}

	@Override
	public int Updaterestaurent(RestaurentPojo restaurent) {

		Connection con = Connections.getConnection();
		int a=0;
		try {
			PreparedStatement pmt = con.prepareStatement(UPDATE_QUERY);

			pmt.setString(1, restaurent.getRestaurentName());
			pmt.setString(2, restaurent.getPhone());
			pmt.setInt(3, restaurent.getRating());
			pmt.setString(4, restaurent.getCusineType());
			pmt.setString(5,restaurent.getEta());
			pmt.setInt(6,restaurent.getRestaurentId());

			a = pmt.executeUpdate();


		} catch (SQLException e) {
			e.printStackTrace();
		}


		return a;
	}

	@Override
	public int deleterestaurent(int id) {

		Connection con = Connections.getConnection();
		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(DELETE_QUERY);

			pmt.setInt(1, id);

			a = pmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}


		return a;
	}


	
	@Override
	public List<RestaurentPojo> getAllrestaurents() {
		
		List<RestaurentPojo> list = new ArrayList<RestaurentPojo>();
		RestaurentPojo restaurent;

		Connection con = Connections.getConnection();
		try {
			PreparedStatement pmt = con.prepareStatement(SELECTALL_QUERY);

			ResultSet res = pmt.executeQuery();

			while(res.next()) {
				int RestaurentId = res.getInt("RestaurentId");
				String RestaurentName = res.getString("RestaurentName");
				String Phone = res.getString("Phone");
				int Rating = res.getInt("Rating");
				String CusineType = res.getString("CusineType");
				boolean IsActive = res.getBoolean("IsActive");
				String Eta = res.getString("Eta");
				int UserId = res.getInt("UserId");
				String ImagePath = res.getString("ImagePath");

				restaurent = new RestaurentPojo(RestaurentId, RestaurentName, Phone,Rating, CusineType, IsActive, Eta, UserId, ImagePath);

				list.add(restaurent);


			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list;
	}

	@Override
	public RestaurentPojo getrestaurent(int id) {
		
		RestaurentPojo restaurent= null;
		
		Connection con = Connections.getConnection();
		try {
			PreparedStatement pmt = con.prepareStatement(SELECT_QUERY);
			pmt.setInt(1, id);

			ResultSet res = pmt.executeQuery();

			while(res.next()) {
				int RestaurentId = res.getInt("RestaurentId");
				String RestaurentName = res.getString("RestaurentName");
				String Phone = res.getString("Phone");
				int Rating = res.getInt("Rating");
				String CusineType = res.getString("CusineType");
				boolean IsActive = res.getBoolean("IsActive");
				String Eta = res.getString("Eta");
				int UserId = res.getInt("UserId");
				String ImagePath = res.getString("ImagePath");

				restaurent = new RestaurentPojo(RestaurentId,RestaurentName,Phone,Rating,CusineType,IsActive,Eta,UserId,ImagePath);



			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return restaurent;
	}

}

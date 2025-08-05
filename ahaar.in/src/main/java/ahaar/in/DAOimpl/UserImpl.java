package ahaar.in.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import ahaar.in.DAO.UserDAO;
import ahaar.in.Models.UserPojo;
import ahaar.in.jdbcConnections.Connections;

public class UserImpl implements UserDAO{

	private static final String INSERT_QUERY = "INSERT into `user` (`UserName`,`Password`,`Email`,`Phone`,`Address`,`Role`,`CreatedLoginDate`,`LastLoginDate`) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
	private static final String UPDATE_QUERY = "UPDATE `user` SET `UserName`=?, `Password`=?, `Email`=?, `Phone`=?, `Address`=? WHERE `UserId`=?";
	private static final String DELETE_QUERY = "DELETE FROM `user` WHERE `UserId`=?";
	private static final String SELECT_QUERY = "SELECT* FROM `user`";
	private static final String SELECT_SINGLE_USER = "SELECT* FROM `user` WHERE `UserId`=?";

	@Override
	public int addUser(UserPojo user) {
		Connection con = Connections.getConnection();
		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(INSERT_QUERY);

			pmt.setString(1, user.getUsername());
			pmt.setString(2, user.getPassword());
			pmt.setString(3, user.getEmail());
			pmt.setString(4, user.getPhone());
			pmt.setString(5, user.getAddress());
			pmt.setString(6, user.getRole());
			pmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
			pmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));


			a = pmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}
		System.out.println("insert");


		return a;		

	}

	@Override
	public int UpdateUser(UserPojo user) {
		Connection con = Connections.getConnection();
		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(UPDATE_QUERY);
			pmt.setString(1, user.getUsername());
			pmt.setString(2, user.getPassword());
			pmt.setString(3, user.getEmail());
			pmt.setString(4, user.getPhone());
			pmt.setString(5, user.getAddress());
			pmt.setInt(6, user.getUserid());



			a = pmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}


		System.out.println("update");
		return a;
	}



	@Override
	public int deleteUser(int id) {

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
	public List<UserPojo> getAllUser() {
		
		List<UserPojo> list = new ArrayList<UserPojo>();

		UserPojo user;

		Connection con = Connections.getConnection();

		try {
			PreparedStatement pmt = con.prepareStatement(SELECT_QUERY);

			ResultSet set = pmt.executeQuery();
			while(set.next()) {
				int UserId= set.getInt("UserId");
				String UserName = set.getString("UserName");
				String Password = set.getString("Password");
				String Email = set.getString("Email");
				String Phone = set.getString("Phone");
				String Address = set.getString("Address");
				String Role = set.getString("Role");
				Timestamp CreatedLoginDate = set.getTimestamp("CreatedLoginDate");
				Timestamp LastLoginDate = set.getTimestamp("LastLoginDate");
				user = new UserPojo(UserId,UserName,Password,Email,Phone,Address,Role,CreatedLoginDate,LastLoginDate);

				list.add(user);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}


		return list;
	}




	@Override
	public UserPojo getUser(int id) {
		
		UserPojo user = null;

		Connection con = Connections.getConnection();

		try {
			PreparedStatement pmt = con.prepareStatement(SELECT_SINGLE_USER);
			pmt.setInt(1, id );

			ResultSet set = pmt.executeQuery();
			while(set.next()) {
				int UserId= set.getInt("UserId");
				String UserName = set.getString("UserName");
				String Password = set.getString("Password");
				String Email = set.getString("Email");
				String Phone = set.getString("Phone");
				String Address = set.getString("Address");
				String Role = set.getString("Role");
				Timestamp CreatedLoginDate = set.getTimestamp("CreatedLoginDate");
				Timestamp LastLoginDate = set.getTimestamp("LastLoginDate");
				user = new UserPojo(UserId,UserName,Password,Email,Phone,Address,Role,CreatedLoginDate,LastLoginDate);
				//it comes the to string and store in the user
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}


		return user;

	}

}

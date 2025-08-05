package ahaar.in.DAOimpl;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ahaar.in.DAO.MenuDAO;
import ahaar.in.Models.MenuPojo;
import ahaar.in.jdbcConnections.Connections;

public class MenuImpl implements MenuDAO{

	private static final String INSERT_QUERY = "INSERT INTO `menu`(`RestaurentId`, `ItemName`, `Description`, `Price`, `Rating`, `IsAvilable`,`ImagePath`) VALUES (?, ?, ?, ?, ?, ?, ?)";
	private static final String UPDATE_QUERY = "UPDATE `menu` SET `ItemName`=?, `Description`=?, `Rating`=?, `IsAvilable`=?,`ImagePath`=? WHERE `MenuId`=? ";
	private static final String DELETE_QUERY = "DELETE FROM `menu` WHERE `MenuId`=?";
	private static final String SELECTALL_QUERY = "SELECT* FROM `menu`";
	private static final String SELECT_QUERY = "SELECT* FROM `menu` WHERE `MenuId`=?";
	private static final String SELECT_ALL_MENU_BY_RESTAURENT_QUERY = "SELECT* FROM `menu` WHERE `RestaurentId`=?";

	@Override
	public int addMenu(MenuPojo menu) {
		Connection con = Connections.getConnection();

		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(INSERT_QUERY);

			pmt.setInt(1, menu.getRestaurentId());
			pmt.setString(2, menu.getItemName());
			pmt.setString(3, menu.getDescription());
			pmt.setFloat(4, menu.getPrice());
			pmt.setInt(5, menu.getRating());
			pmt.setBoolean(6, menu.getIsAvilable());
			pmt.setString(7, menu.getImagePath());

			a = pmt.executeUpdate();


		} catch (SQLException e) {
			e.printStackTrace();
		}

		return a;
	}

	@Override
	public int UpdateMenu(MenuPojo menu) {

		Connection con = Connections.getConnection();

		int a=0;

		try {
			PreparedStatement pmt = con.prepareStatement(UPDATE_QUERY);

			pmt.setString(1,menu.getItemName());
			pmt.setString(2,menu.getDescription());
			pmt.setInt(3,menu.getRating());
			pmt.setInt(4,menu.getMenuId());
			pmt.setBoolean(5,menu.getIsAvilable());
			pmt.setString(5,menu.getImagePath());

			a = pmt.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}


		return a;
	}

	@Override
	public int deleteMenu(int id) {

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
	public List<MenuPojo> getAllMenu() {

		List<MenuPojo> list = new ArrayList<>();

		MenuPojo menuPojo;

		Connection con = Connections.getConnection();

		try {
			PreparedStatement pmt = con.prepareStatement(SELECTALL_QUERY);

			ResultSet res = pmt.executeQuery();

			while(res.next()) {
				int MenuId = res.getInt("MenuId");
				int RestaurentId = res.getInt("RestaurentId");
				String ItemName = res.getString("ItemName");
				String Description = res.getString("Description");
				float Price = res.getFloat("Price");
				int Rating = res.getInt("Rating");
				boolean IsAvilable = res.getBoolean("IsAvilable");
				String ImagePath = res.getString("ImagePath");

				menuPojo = new MenuPojo(MenuId, RestaurentId, ItemName, Description, Price, Rating, IsAvilable,ImagePath);

				list.add(menuPojo);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public MenuPojo getMenu(int id) {
		MenuPojo menuPojo = null;

		Connection con = Connections.getConnection();

		try {
			PreparedStatement pmt = con.prepareStatement(SELECT_QUERY);
			pmt.setInt(1, id);

			ResultSet res = pmt.executeQuery();

			while(res.next()) {
				int MenuId = res.getInt("MenuId");
				int RestaurentId = res.getInt("RestaurentId");
				String ItemName = res.getString("ItemName");
				String Description = res.getString("Description");
				float Price = res.getFloat("Price");
				int Rating = res.getInt("Rating");
				boolean IsAvilable = res.getBoolean("IsAvilable");
				String ImagePath = res.getString("ImagePath");

				menuPojo = new MenuPojo(MenuId, RestaurentId, ItemName, Description, Price, Rating, IsAvilable,ImagePath);

			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return menuPojo;
	}

	@Override
	public List<MenuPojo> getAllMenuByResturent(int Resturentid) {

		List<MenuPojo> list = new ArrayList<>();

		MenuPojo menuPojo;

		Connection con = Connections.getConnection();

		PreparedStatement pmt;
		try {
			pmt = con.prepareStatement(SELECT_ALL_MENU_BY_RESTAURENT_QUERY);
			
			pmt.setInt(1, Resturentid);

			ResultSet res = pmt.executeQuery();

			while(res.next()) {
				int MenuId = res.getInt("MenuId");
				int RestaurentId = res.getInt("RestaurentId");
				String ItemName = res.getString("ItemName");
				String Description = res.getString("Description");
				float Price = res.getFloat("Price");
				int Rating = res.getInt("Rating");
				boolean IsAvilable = res.getBoolean("IsAvilable");
				String ImagePath = res.getString("ImagePath");

				menuPojo = new MenuPojo(MenuId, RestaurentId, ItemName, Description, Price, Rating, IsAvilable,ImagePath);
				list.add(menuPojo);
			}

		} catch (SQLException e) {
			e.printStackTrace();

		}
		return list;
	}

}

package ahaar.in.DAO;

import java.util.List;

import ahaar.in.Models.MenuPojo;


public interface MenuDAO {
	
int addMenu(MenuPojo menu);
	
	int UpdateMenu(MenuPojo menu);
	
	int deleteMenu(int id);
	
	MenuPojo getMenu(int id);  // it gives the one single user total details that's why we use the UserPojo type
	
	List<MenuPojo> getAllMenu();
	
	List<MenuPojo> getAllMenuByResturent(int Resturentid);

}

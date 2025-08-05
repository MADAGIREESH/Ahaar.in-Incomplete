package ahaar.in.DAO;

import java.util.List;
import ahaar.in.Models.UserPojo;


public interface UserDAO {
	
	
	int addUser(UserPojo user);
	
	int UpdateUser(UserPojo user);
	
	int deleteUser(int id);
	
	UserPojo getUser(int id);  // it gives the one single user total details that's why we use the UserPojo type
	
	List<UserPojo> getAllUser();
	

}

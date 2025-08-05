package ahaar.in.DAO;

import java.util.List;

import ahaar.in.Models.RestaurentPojo;

public interface RestaurentDAO {
	
	int addrestaurent(RestaurentPojo restaurent);
	
	int Updaterestaurent(RestaurentPojo restaurent);
	
	int deleterestaurent(int id);
	
	RestaurentPojo getrestaurent(int id);  // it gives the one single user total details that's why we use the UserPojo type
	
	List<RestaurentPojo> getAllrestaurents();

}

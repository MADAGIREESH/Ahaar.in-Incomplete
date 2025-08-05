package ahaar.in.Models;


public class RestaurentPojo {
	
	private int restaurentId;
	private String RestaurentName;
	private String Phone;
	private int Rating;
	private String CusineType;
	private boolean IsActive;
	private String Eta;
	private int UserId;
	private String ImagePath;
	
	

	public RestaurentPojo() {
	}


	public RestaurentPojo(int restaurentId, String restaurentName, String phone, int rating, String cusineType,
			boolean isActive, String eta, int userId, String imagePath) {
		this.restaurentId = restaurentId;
		RestaurentName = restaurentName;
		Phone = phone;
		Rating = rating;
		CusineType = cusineType;
		IsActive = isActive;
		Eta = eta;
		UserId = userId;
		ImagePath = imagePath;
	}


	public int getRestaurentId() {
		return restaurentId;
	}


	public void setRestaurentId(int restaurentId) {
		this.restaurentId = restaurentId;
	}


	public String getRestaurentName() {
		return RestaurentName;
	}


	public void setRestaurentName(String restaurentName) {
		RestaurentName = restaurentName;
	}


	public String getPhone() {
		return Phone;
	}


	public void setPhone(String phone) {
		Phone = phone;
	}


	public int getRating() {
		return Rating;
	}


	public void setRating(int rating) {
		Rating = rating;
	}


	public String getCusineType() {
		return CusineType;
	}


	public void setCusineType(String cusineType) {
		CusineType = cusineType;
	}


	public boolean getIsActive() {
		return IsActive;
	}


	public void setIsActive(boolean isActive) {
		IsActive = isActive;
	}


	public String getEta() {
		return Eta;
	}


	public void setEta(String eta) {
		Eta = eta;
	}


	public int getUserId() {
		return UserId;
	}


	public void setUserId(int userId) {
		UserId = userId;
	}


	public String getImagePath() {
		return ImagePath;
	}


	public void setImagePath(String imagePath) {
		ImagePath = imagePath;
	}


	@Override
	public String toString() {
		return "RestaurentPojo [restaurentId=" + restaurentId + ", RestaurentName=" + RestaurentName + ", Phone="
				+ Phone + ", Rating=" + Rating + ", CusineType=" + CusineType + ", IsActive=" + IsActive + ", Eta="
				+ Eta + ", UserId=" + UserId + ", ImagePath=" + ImagePath + "]";
	}



}
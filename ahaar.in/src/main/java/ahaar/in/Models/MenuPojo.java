package ahaar.in.Models;

public class MenuPojo {
	
	private int MenuId;
	private int RestaurentId;
	private String ItemName;
	private String Description;
	private Float Price;
	private int Rating;
	private boolean IsAvilable;
	private String ImagePath;
	
	public MenuPojo() {
	}

	public MenuPojo(int menuId, int restaurentId, String itemName, String description, Float price, int rating,
			boolean isAvilable, String imagePath) {
		MenuId = menuId;
		RestaurentId = restaurentId;
		ItemName = itemName;
		Description = description;
		Price = price;
		Rating = rating;
		IsAvilable = isAvilable;
		ImagePath = imagePath;
	}

	public int getMenuId() {
		return MenuId;
	}

	public void setMenuId(int menuId) {
		MenuId = menuId;
	}

	public int getRestaurentId() {
		return RestaurentId;
	}

	public void setRestaurentId(int restaurentId) {
		RestaurentId = restaurentId;
	}

	public String getItemName() {
		return ItemName;
	}

	public void setItemName(String itemName) {
		ItemName = itemName;
	}

	public String getDescription() {
		return Description;
	}

	public void setDescription(String description) {
		Description = description;
	}

	public Float getPrice() {
		return Price;
	}

	public void setPrice(Float price) {
		Price = price;
	}

	public int getRating() {
		return Rating;
	}

	public void setRating(int rating) {
		Rating = rating;
	}

	public boolean getIsAvilable() {
		return IsAvilable;
	}

	public void setIsAvilable(boolean isAvilable) {
		IsAvilable = isAvilable;
	}

	public String getImagePath() {
		return ImagePath;
	}

	public void setImagePath(String imagePath) {
		ImagePath = imagePath;
	}

	@Override
	public String toString() {
		return "MenuPojo [MenuId=" + MenuId + ", RestaurentId=" + RestaurentId + ", ItemName=" + ItemName
				+ ", Description=" + Description + ", Price=" + Price + ", Rating=" + Rating + ", IsAvilable="
				+ IsAvilable + ", ImagePath=" + ImagePath + "]";
	}

	
	

}

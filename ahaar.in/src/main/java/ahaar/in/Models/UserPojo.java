package ahaar.in.Models;

import java.sql.Timestamp;

public class UserPojo {
	
	private int userid;
	private String username;
	private String password;
	private String email;
	private String phone;
	private String role;
	private String address;
	private Timestamp createLoginDate;
	private Timestamp lastLoginDate;
	
	
	public UserPojo() {
	}


	public UserPojo(String username, String password, String email, String phone, String role, String address) {
		this.username = username;
		this.password = password;
		this.email = email;
		this.phone = phone;
		this.role = role;
		this.address = address;
	}




	public UserPojo(int userid, String username, String password, String email, String phone, String role,
			String address) {
		this.userid = userid;
		this.username = username;
		this.password = password;
		this.email = email;
		this.phone = phone;
		this.role = role;
		this.address = address;
	}




	public UserPojo(int userid, String username, String password, String email, String phone, String role,
			String address, Timestamp createLoginDate, Timestamp lastLoginDate) {
		this.userid = userid;
		this.username = username;
		this.password = password;
		this.email = email;
		this.phone = phone;
		this.role = role;
		this.address = address;
		this.createLoginDate = createLoginDate;
		this.lastLoginDate = lastLoginDate;
	}

	public int getUserid() {
		return userid;
	}

	public void setUserid(int userid) {
		this.userid = userid;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Timestamp getCreateLoginDate() {
		return createLoginDate;
	}

	public void setCreateLoginDate(Timestamp createLoginDate) {
		this.createLoginDate = createLoginDate;
	}

	public Timestamp getLastLoginDate() {
		return lastLoginDate;
	}

	public void setLastLoginDate(Timestamp lastLoginDate) {
		this.lastLoginDate = lastLoginDate;
	}




	@Override
	public String toString() {
		return "UserPojo [userid=" + userid + ", username=" + username + ", password=" + password + ", email=" + email
				+ ", phone=" + phone + ", role=" + role + ", address=" + address + ", createLoginDate="
				+ createLoginDate + ", lastLoginDate=" + lastLoginDate + "]";
	}
	
	

}

package com.example.filter_interceptor_demo.dto;

public class HomeDto {

	private String homeName;
	private String doorNo;
	private String streetName;
	private String city;
	private String state;
	public String getHomeName() {
		return homeName;
	}
	public void setHomeName(String homeName) {
		this.homeName = homeName;
	}
	public String getDoorNo() {
		return doorNo;
	}
	public void setDoorNo(String doorNo) {
		this.doorNo = doorNo;
	}
	public String getStreetName() {
		return streetName;
	}
	public void setStreetName(String streetName) {
		this.streetName = streetName;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	@Override
	public String toString() {
		return "HomeDto [homeName=" + homeName + ", doorNo=" + doorNo + ", streetName=" + streetName + ", city=" + city
				+ ", state=" + state + "]";
	}
	
}

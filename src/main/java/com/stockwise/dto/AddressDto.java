package com.stockwise.dto;

public class AddressDto {
	
	private long id;
	
	private String country;
	
	private String state;
	
	private String city;
	
	private String pincode;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public AddressDto(String country, String state, String city, String pincode) {
		
		this.country = country;
		this.state = state;
		this.city = city;
		this.pincode = pincode;
	}

	public AddressDto() {
	
	}
	
	

}

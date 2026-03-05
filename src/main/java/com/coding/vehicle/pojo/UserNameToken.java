package com.coding.vehicle.pojo;

import com.fasterxml.jackson.annotation.JsonSetter;


public class UserNameToken {
	
	
	private String User_id;
	private String Password;
	private String ExternalPartyName;
	public String getUser_id() {
		return User_id;
	}
	
	@JsonSetter("User_id")
	public void setUser_id(String user_id) {
		User_id = user_id;
	}
	public String getPassword() {
		return Password;
	}
	
	@JsonSetter("Password")
	public void setPassword(String password) {
		Password = password;
	}
	public String getExternalPartyName() {
		return ExternalPartyName;
	}
	@JsonSetter("ExternalPartyName")
	public void setExternalPartyName(String externalPartyName) {
		ExternalPartyName = externalPartyName;
	}
	
	
	
}

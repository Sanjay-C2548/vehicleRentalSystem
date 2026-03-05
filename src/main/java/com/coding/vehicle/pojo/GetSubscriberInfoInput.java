package com.coding.vehicle.pojo;

import com.fasterxml.jackson.annotation.JsonSetter;

public class GetSubscriberInfoInput {

	private String USER_ID; 
	private String  ACCOUNT_NUMBER;
	private UserNameToken UserNameToken;
	public UserNameToken getUserNameToken() {
		return UserNameToken;
	}
	
	@JsonSetter("UserNameToken")
	public void setUserNameToken(UserNameToken userNameToken) {
		UserNameToken = userNameToken;
	}
	public String getACCOUNT_NUMBER() {
		return ACCOUNT_NUMBER;
	}
	@JsonSetter("ACCOUNT_NUMBER")
	public void setACCOUNT_NUMBER(String aCCOUNT_NUMBER) {
		ACCOUNT_NUMBER = aCCOUNT_NUMBER;
	}
	public String getUSER_ID() {
		return USER_ID;
	}
	@JsonSetter("USER_ID")
	public void setUSER_ID(String uSER_ID) {
		USER_ID = uSER_ID;
	}

	@Override
	public String toString() {
		return "GetSubscriberInfoInput [USER_ID=" + USER_ID + ", ACCOUNT_NUMBER=" + ACCOUNT_NUMBER + ", UserNameToken=" + UserNameToken + "]";
	}

	
}

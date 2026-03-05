package com.coding.vehicle.pojo;

import com.fasterxml.jackson.annotation.JsonSetter;

public class Account {
	private String UserId;
	private String CustomerNumber;
	private ListOfServiceRequest ListOfServiceRequest;
	public String getUserId() {
		return UserId;
	}
	
	@JsonSetter("UserId")
	public void setUserId(String userId) {
		UserId = userId;
	}
	public String getCustomerNumber() {
		return CustomerNumber;
	}
	@JsonSetter("CustomerNumber")
	public void setCustomerNumber(String customerNumber) {
		CustomerNumber = customerNumber;
	}
	public ListOfServiceRequest getListOfServiceRequest() {
		return ListOfServiceRequest;
	}
	@JsonSetter("ListOfServiceRequest")
	public void setListOfServiceRequest(ListOfServiceRequest listOfServiceRequest) {
		ListOfServiceRequest = listOfServiceRequest;
	}

	@Override
	public String toString() {
		return "Account [UserId=" + UserId + ", CustomerNumber=" + CustomerNumber + ", ListOfServiceRequest=" + ListOfServiceRequest + "]";
	}
	
}

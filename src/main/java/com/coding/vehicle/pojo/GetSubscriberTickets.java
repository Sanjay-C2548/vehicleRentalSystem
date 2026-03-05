package com.coding.vehicle.pojo;

import com.fasterxml.jackson.annotation.JsonSetter;

public class GetSubscriberTickets {
	private UserNameToken UserNameToken;
	private GetSubscriberTicketWF_Input GetSubscriberTicketWF_Input;
	public UserNameToken getUserNameToken() {
		return UserNameToken;
	}
	@JsonSetter("UserNameToken")
	public void setUserNameToken(UserNameToken userNameToken) {
		UserNameToken = userNameToken;
	}
	public GetSubscriberTicketWF_Input getGetSubscriberTicketWF_Input() {
		return GetSubscriberTicketWF_Input;
	}
	
	@JsonSetter("GetSubscriberTicketWF_Input")
	public void setGetSubscriberTicketWF_Input(GetSubscriberTicketWF_Input getSubscriberTicketWF_Input) {
		GetSubscriberTicketWF_Input = getSubscriberTicketWF_Input;
	}
	
	
	
	
}

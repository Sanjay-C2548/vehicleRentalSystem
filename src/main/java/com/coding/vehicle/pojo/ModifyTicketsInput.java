package com.coding.vehicle.pojo;

import com.fasterxml.jackson.annotation.JsonSetter;

public class ModifyTicketsInput {

	private UserNameToken UserNameToken; 
	
	private ModifyTicketsWF_Input ModifyTicketsWF_Input;
	
	public UserNameToken getUserNameToken() {
		return UserNameToken;
	}
	
	@JsonSetter("UserNameToken")
	public void setUserNameToken(UserNameToken userNameToken) {
		UserNameToken = userNameToken;
	}

	public ModifyTicketsWF_Input getModifyTicketsWF_Input() {
		return ModifyTicketsWF_Input;
	}

	@JsonSetter("ModifyTicketsWF_Input")
	public void setModifyTicketsWF_Input(ModifyTicketsWF_Input modifyTicketsWF_Input) {
		ModifyTicketsWF_Input = modifyTicketsWF_Input;
	}
	
}

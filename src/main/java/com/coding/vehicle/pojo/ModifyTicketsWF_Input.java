package com.coding.vehicle.pojo;

import com.fasterxml.jackson.annotation.JsonSetter;

public class ModifyTicketsWF_Input {
	private String transactionId;
	private ListOfModifytikcetthinio ListOfModifytikcetthinio;
	public String getTransactionId() {
		return transactionId;
	}
	
	@JsonSetter("transactionId")
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	
	public ListOfModifytikcetthinio getListOfModifytikcetthinio() {
		return ListOfModifytikcetthinio;
	}
	@JsonSetter("ListOfModifytikcetthinio")
	public void setListOfModifytikcetthinio(ListOfModifytikcetthinio listOfModifytikcetthinio) {
		ListOfModifytikcetthinio = listOfModifytikcetthinio;
	}
}

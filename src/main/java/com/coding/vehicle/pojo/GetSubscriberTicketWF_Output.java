package com.coding.vehicle.pojo;

public class GetSubscriberTicketWF_Output {
	private String errorNo;
	private String  errorMessage;
	private ListOfGetsubscriberticketsio ListOfGetsubscriberticketsio;
	public String getErrorNo() {
		return errorNo;
	}
	public void setErrorNo(String errorNo) {
		this.errorNo = errorNo;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public ListOfGetsubscriberticketsio getListOfGetsubscriberticketsio() {
		return ListOfGetsubscriberticketsio;
	}
	public void setListOfGetsubscriberticketsio(ListOfGetsubscriberticketsio listOfGetsubscriberticketsio) {
		ListOfGetsubscriberticketsio = listOfGetsubscriberticketsio;
	}
	@Override
	public String toString() {
		return "GetSubscriberTicketWF_Output [errorNo=" + errorNo + ", errorMessage=" + errorMessage + ", ListOfGetsubscriberticketsio=" + ListOfGetsubscriberticketsio + "]";
	}
	
	
	
	
}

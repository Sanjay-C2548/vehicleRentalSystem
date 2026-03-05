package com.coding.vehicle.pojo;

import com.fasterxml.jackson.annotation.JsonSetter;

public class GetSubscriberTicketWF_Input {
	private ListOfGetsubscriberticketsio ListOfGetsubscriberticketsio;
	
	public ListOfGetsubscriberticketsio getListOfGetsubscriberticketsio() {
		return ListOfGetsubscriberticketsio;
	}

	@JsonSetter("ListOfGetsubscriberticketsio")
	public void setListOfGetsubscriberticketsio(ListOfGetsubscriberticketsio listOfGetsubscriberticketsio) {
		ListOfGetsubscriberticketsio = listOfGetsubscriberticketsio;
	}
}

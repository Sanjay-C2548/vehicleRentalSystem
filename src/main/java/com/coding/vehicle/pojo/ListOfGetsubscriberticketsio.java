package com.coding.vehicle.pojo;

import com.fasterxml.jackson.annotation.JsonSetter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class ListOfGetsubscriberticketsio {
	private Account Account;
	private String transantionId;
	

	public Account getAccount() {
		return Account;
	}

	@JsonSetter("Account")
	public void setAccount(Account account) {
		Account = account;
	}

	public String getTransantionId() {
		return transantionId;
	}

	public void setTransantionId(String transantionId) {
		this.transantionId = transantionId;
	}

	@Override
	public String toString() {
		return "ListOfGetsubscriberticketsio [Account=" + Account + ", transantionId=" + transantionId + "]";
	}
	
	public static void main(String[] args) {
	String test="Contact customer care\\nSynthetic test result: {id: 9406C211-7EF9-4491-8B01-645F57C37CD6, result: {group: , status: Good, average_packetloss: 0, average_latency: 26, failedips: \"\"}}";
	//	String test = "Contact customer care\nSynthetic test result: {id: 9406C211-7EF9-4491-8B01-645F57C37CD6, result: {group: , status: Good, average_packetloss: 0, average_latency: 26, failedips: ""}}";
		GetSubscriberTicketOutput getSubTickets = new Gson().fromJson((test.trim()), new TypeToken<GetSubscriberTicketOutput>() {
		}.getType());
		
	}
	
}

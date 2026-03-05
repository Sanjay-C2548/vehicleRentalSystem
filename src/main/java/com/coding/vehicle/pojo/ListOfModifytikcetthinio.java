package com.coding.vehicle.pojo;

import com.fasterxml.jackson.annotation.JsonSetter;

public class ListOfModifytikcetthinio {
	private ServiceRequest_Lightweight ServiceRequest_Lightweight;

	public ServiceRequest_Lightweight getServiceRequest_Lightweight() {
		return ServiceRequest_Lightweight;
	}

	@JsonSetter("ServiceRequest-Lightweight")
	public void setServiceRequest_Lightweight(ServiceRequest_Lightweight serviceRequest_Lightweight) {
		ServiceRequest_Lightweight = serviceRequest_Lightweight;
	}
	
}

package com.coding.vehicle.pojo;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonSetter;

public class ListOfServiceRequest {
	ServiceRequest serviceRequestData;
	List<ServiceRequest> ServiceRequest;
	public ServiceRequest getServiceRequestData() {
		return serviceRequestData;
	}
	@JsonSetter("ServiceRequest")
	public void setServiceRequestData(ServiceRequest serviceRequestData) {
		this.serviceRequestData = serviceRequestData;
	}
	public List<ServiceRequest> getServiceRequest() {
		return ServiceRequest;
	}
	public void setServiceRequest(List<ServiceRequest> serviceRequest) {
		ServiceRequest = serviceRequest;
	}
	@Override
	public String toString() {
		return "ListOfServiceRequest [serviceRequestData=" + serviceRequestData + ", ServiceRequest=" + ServiceRequest + "]";
	}

}

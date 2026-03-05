package com.coding.vehicle.pojo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSetter;

public class ServiceRequest_Lightweight {
	private String SubResolutionCode;
	private String ServiceTeam;
	private String Comments;
	private String TicketCategory;
	private String ETR;
	private String CSAT;
	private String TicketDescription;
	private String AssignedTo;
	private String Priority;
	private String ResolutionCode;
	private String Approval;
	private String SRNumber;
	private String CallBackDateTime;
	private String Status;
	private String TicketNature;
	public String getSubResolutionCode() {
		return SubResolutionCode;
	}
	
	@JsonSetter("SubResolutionCode")
	public void setSubResolutionCode(String subResolutionCode) {
		SubResolutionCode = subResolutionCode;
	}
	public String getServiceTeam() {
		return ServiceTeam;
	}
	
	@JsonSetter("ServiceTeam")
	public void setServiceTeam(String serviceTeam) {
		ServiceTeam = serviceTeam;
	}
	public String getComments() {
		return Comments;
	}
	@JsonSetter("Comments")
	public void setComments(String comments) {
		Comments = comments;
	}
	public String getTicketCategory() {
		return TicketCategory;
	}
	@JsonIgnore
	public void setTicketCategory(String ticketCategory) {
		TicketCategory = ticketCategory;
	}
	public String getETR() {
		return ETR;
	}
	@JsonSetter("ETR")
	public void setETR(String eTR) {
		ETR = eTR;
	}
	public String getCSAT() {
		return CSAT;
	}
	@JsonSetter("CSAT")
	public void setCSAT(String cSAT) {
		CSAT = cSAT;
	}
	public String getTicketDescription() {
		return TicketDescription;
	}
	
	@JsonSetter("TicketDescription")
	public void setTicketDescription(String ticketDescription) {
		TicketDescription = ticketDescription;
	}
	public String getAssignedTo() {
		return AssignedTo;
	}
	@JsonSetter("AssignedTo")
	public void setAssignedTo(String assignedTo) {
		AssignedTo = assignedTo;
	}
	public String getPriority() {
		return Priority;
	}
	@JsonSetter("Priority")
	public void setPriority(String priority) {
		Priority = priority;
	}
	public String getResolutionCode() {
		return ResolutionCode;
	}
	@JsonSetter("ResolutionCode")
	public void setResolutionCode(String resolutionCode) {
		ResolutionCode = resolutionCode;
	}
	public String getApproval() {
		return Approval;
	}
	@JsonSetter("Approval")
	public void setApproval(String approval) {
		Approval = approval;
	}
	public String getSRNumber() {
		return SRNumber;
	}
	@JsonSetter("SRNumber")
	public void setSRNumber(String sRNumber) {
		SRNumber = sRNumber;
	}
	public String getCallBackDateTime() {
		return CallBackDateTime;
	}
	@JsonSetter("CallBackDateTime")
	public void setCallBackDateTime(String callBackDateTime) {
		CallBackDateTime = callBackDateTime;
	}
	public String getStatus() {
		return Status;
	}
	@JsonSetter("Status")
	public void setStatus(String status) {
		Status = status;
	}
	public String getTicketNature() {
		return TicketNature;
	}
	@JsonIgnore
	public void setTicketNature(String ticketNature) {
		TicketNature = ticketNature;
	}
}

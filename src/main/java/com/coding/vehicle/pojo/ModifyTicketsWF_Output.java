package com.coding.vehicle.pojo;

public class ModifyTicketsWF_Output {
	private String errorNo;
	private String errorMessage;
	private String SRNumber;
	private String transcationId;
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
	public String getSRNumber() {
		return SRNumber;
	}
	public void setSRNumber(String sRNumber) {
		SRNumber = sRNumber;
	}
	public String getTranscationId() {
		return transcationId;
	}
	public void setTranscationId(String transcationId) {
		this.transcationId = transcationId;
	}
	@Override
	public String toString() {
		return "ModifyTicketsWF_Output [errorNo=" + errorNo + ", errorMessage=" + errorMessage + ", SRNumber=" + SRNumber + ", transcationId=" + transcationId + "]";
	}
	
}

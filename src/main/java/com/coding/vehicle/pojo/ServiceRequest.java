package com.coding.vehicle.pojo;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonSetter;

public class ServiceRequest {
	private Date ToDate;
	private Date  FromDate;
	private String  SRNumber;
	private String  Status;
	private String Category;
	private String  ETR;
	private String Nature;
	
	
	public String getCategory() {
		return Category;
	}
	public void setCategory(String category) {
		Category = category;
	}
	public String getETR() {
		return ETR;
	}
	public void setETR(String eTR) {
		ETR = eTR;
	}
	public String getNature() {
		return Nature;
	}
	public void setNature(String nature) {
		Nature = nature;
	}
	public Date getToDate() {
		return ToDate;
	}
	
	@JsonSetter("ToDate")
	public void setToDate(Date toDate) {
		ToDate = toDate;
	}
	
	
	public Date getFromDate() {
		return FromDate;
	}
	
	@JsonSetter("FromDate")
	public void setFromDate(Date fromDate) {
		FromDate = fromDate;
	}
	public String getSRNumber() {
		return SRNumber;
	}
	
	@JsonSetter("SRNumber")
	public void setSRNumber(String sRNumber) {
		SRNumber = sRNumber;
	}
	public String getStatus() {
		return Status;
	}
	@JsonSetter("Status")
	public void setStatus(String status) {
		Status = status;
	}
	@Override
	public String toString() {
		return "ServiceRequest [ToDate=" + ToDate + ", FromDate=" + FromDate + ", SRNumber=" + SRNumber + ", Status=" + Status + ", Category=" + Category + ", ETR=" + ETR + ", Nature=" + Nature + "]";
	}
}

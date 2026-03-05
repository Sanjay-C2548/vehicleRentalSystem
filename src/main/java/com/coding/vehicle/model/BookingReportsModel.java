package com.coding.vehicle.model;

import java.util.Date;

public class BookingReportsModel {

    private int bookingId;
    private String userName;
    private String model;
    private Date startDate;
    private Date endDate;
    private String pickUpPlace;
    private String vehicleNum;
    private boolean status;
    private String aadharNumber;
    private boolean preBooked;

    public BookingReportsModel(){

    }

    public BookingReportsModel(int bookingId, String userName, String model, Date startDate, Date endDate, String pickUpPlace, String vehicleNum, boolean status, String aadharNumber, boolean preBooked) {
        this.bookingId = bookingId;
        this.userName = userName;
        this.model = model;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pickUpPlace = pickUpPlace;
        this.vehicleNum = vehicleNum;
        this.status = status;
        this.aadharNumber = aadharNumber;
        this.preBooked = preBooked;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getPickUpPlace() {
        return pickUpPlace;
    }

    public void setPickUpPlace(String pickUpPlace) {
        this.pickUpPlace = pickUpPlace;
    }

    public String getVehicleNum() {
        return vehicleNum;
    }

    public void setVehicleNum(String vehicleNum) {
        this.vehicleNum = vehicleNum;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public boolean isPreBooked() {
        return preBooked;
    }

    public void setPreBooked(boolean preBooked) {
        this.preBooked = preBooked;
    }


}

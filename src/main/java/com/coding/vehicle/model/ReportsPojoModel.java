package com.coding.vehicle.model;

import java.util.List;

public class ReportsPojoModel {

    private List<BookingReportsModel> bookingReportsModels;
    private int totalList;

    public ReportsPojoModel(){

    }

    public List<BookingReportsModel> getBookingReportsModels() {
        return bookingReportsModels;
    }

    public void setBookingReportsModels(List<BookingReportsModel> bookingReportsModels) {
        this.bookingReportsModels = bookingReportsModels;
    }

    public int getTotalList() {
        return totalList;
    }

    public void setTotalList(int totalList) {
        this.totalList = totalList;
    }

    @Override
    public String toString() {
        return "ReportsPojoModel{" +
                "bookingReportsModels=" + bookingReportsModels +
                ", totalList=" + totalList +
                '}';
    }
}

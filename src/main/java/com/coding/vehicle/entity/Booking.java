package com.coding.vehicle.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.Date;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="booking_id")
    private int bookingId;

    @ManyToOne
    @JoinColumn(name ="user_id", referencedColumnName = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name="vehicle_id", referencedColumnName = "vehicle_id")
    private Vehicle vehicle;

    @Column(name="end_date")
    private Date endDate;
    private boolean status;

    private String phno;
    @Column(name="pick_up_place")
    private String pickUpPlace;
    @Column(name="number_of_days")
    private int numberOfDays;
    @Column(name="start_date")
    private Date startDate;

    @Column(name="aadhar_number")
    private String aadharNumber;

    @Column(name = "prebooked")
    private boolean preBooked;

    public Booking(){

    }

    public Booking(User user, Vehicle vehicle, Date endDate, boolean status, String phno, String pickUpPlace, int numberOfDays, Date startDate, String aadharNumber) {
        this.user = user;
        this.vehicle = vehicle;
        this.endDate = endDate;
        this.status = status;
        this.phno = phno;
        this.pickUpPlace = pickUpPlace;
        this.numberOfDays = numberOfDays;
        this.startDate = startDate;
        this.aadharNumber = aadharNumber;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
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

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getPhno() {
        return phno;
    }

    public void setPhno(String phno) {
        this.phno = phno;
    }

    public String getPickUpPlace() {
        return pickUpPlace;
    }

    public void setPickUpPlace(String pickUpPlace) {
        this.pickUpPlace = pickUpPlace;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    public void setNumberOfDays(int numberOfDays) {
        this.numberOfDays = numberOfDays;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public boolean getPreBooked() {
        return preBooked;
    }

    public void setPreBooked(boolean preBooked) {
        this.preBooked = preBooked;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", user=" + user +
                ", vehicle=" + vehicle +
                ", endDate=" + endDate +
                ", status=" + status +
                ", phno='" + phno + '\'' +
                ", pickUpPlace='" + pickUpPlace + '\'' +
                ", numberOfDays=" + numberOfDays +
                ", startDate=" + startDate +
                ", aadharNumber='" + aadharNumber + '\'' +
                ", preBooked='" + preBooked + '\'' +
                '}';
    }
}

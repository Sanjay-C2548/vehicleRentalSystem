package com.coding.vehicle.entity;

import javax.persistence.*;

@Entity
@Table(name="accountdetailsofvehiclerentalsystem")
public class Accountdetailsofvehiclerentalsystem {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @Column(name = "account_id")
    private int accountId;
    @Column(name = "account_number")
    private String accountNumber;
    @Column(name = "account_holder_name")
    private String accountHolderName;
    private int balance;

    @ManyToOne
    @JoinColumn(name ="user_id", referencedColumnName = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name ="parent_account_id", referencedColumnName = "account_id")
    private Accountdetailsofvehiclerentalsystem accountdetailsofvehiclerentalsystem;

    private String amount;
    @ManyToOne
    @JoinColumn(name ="bookingid", referencedColumnName = "booking_id")
    private Booking bookingId;
    @Column (name ="bookingcancelled")
    private boolean isBookingCancelled;

    public Accountdetailsofvehiclerentalsystem(){

    }

    public Accountdetailsofvehiclerentalsystem(String accountNumber, String accountHolderName, int balance, User user) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.user = user;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Accountdetailsofvehiclerentalsystem getAccountdetailsofvehiclerentalsystem() {
        return accountdetailsofvehiclerentalsystem;
    }

    public void setAccountdetailsofvehiclerentalsystem(Accountdetailsofvehiclerentalsystem accountdetailsofvehiclerentalsystem) {
        this.accountdetailsofvehiclerentalsystem = accountdetailsofvehiclerentalsystem;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public Booking getBookingId() {
        return bookingId;
    }

    public void setBookingId(Booking bookingId) {
        this.bookingId = bookingId;
    }

    public boolean isBookingCancelled() {
        return isBookingCancelled;
    }

    public void setBookingCancelled(boolean bookingCancelled) {
        isBookingCancelled = bookingCancelled;
    }

    @Override
    public String toString() {
        return "Accountdetailsofvehiclerentalsystem{" +
                "accountId=" + accountId +
                ", accountNumber='" + accountNumber + '\'' +
                ", accountHolderName='" + accountHolderName + '\'' +
                ", balance=" + balance +
                ", user=" + user +
                ", accountdetailsofvehiclerentalsystem=" + accountdetailsofvehiclerentalsystem +
                ", amount='" + amount + '\'' +
                ", bookingId=" + bookingId +
                ", isBookingCancelled=" + isBookingCancelled +
                '}';
    }
}

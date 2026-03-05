package com.coding.vehicle.service;

import com.coding.vehicle.entity.Accountdetailsofvehiclerentalsystem;
import com.coding.vehicle.entity.CancellationReasons;
import com.coding.vehicle.entity.User;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public interface BookingService {

    public int bookingVehicle(User userDetials, String BikeName, String phno, String pickUpPlace, int numberOfDays, int amount, String aadharNumber, Date startDate, Date endDate);
    public Date calculateEndDate(int numberOfDays, Date currentDate);

    public void retainVehicle();

    public void bookPreBookedVehicle();

    public boolean checkVehicleIsPreBooked(int vehicleId, Date startDate, Date endDate);

    public int extendingVehicleForTheUser(User userDetails, String modelName, String phno, int numberOfDays, int amount, String aadharNumber);
    public boolean updateParentChildAccountDetails(Accountdetailsofvehiclerentalsystem accountdetailsofvehiclerentalsystem, int loggedInUserId, String amount);
    public Accountdetailsofvehiclerentalsystem getAdminParentAccountDetails(String accountNumber);

    public List<CancellationReasons> getCancellationReasons();
    public int cancelBooking(User userDetails, String vehicleNum);
    String generateOtp();
}

package com.coding.vehicle.controller;

import com.coding.vehicle.StatusMsg.StatusCode;
import com.coding.vehicle.StatusMsg.StatusMsg;
import com.coding.vehicle.entity.CancellationReasons;
import com.coding.vehicle.entity.User;
import com.coding.vehicle.response.ApiResponse;
import com.coding.vehicle.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api")
public class BookingController {

    @Autowired
    private BookingService bookingVehicle;
    private static Logger log = Logger.getLogger(BookingController.class.getName());
    @PostMapping("/vehicleBooking")
    public ApiResponse bookYourVehicle(@RequestParam String userName,
                                       @RequestParam String modelName, @RequestParam String phno,
                                       @RequestParam String pickUpPlace, @RequestParam int numberOfDays,
                                       @RequestParam int amount, @RequestParam String aadharNumber, @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")  Date startDate,
                                       @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")  Date endDate, HttpSession session){

        log.info("entered into bookYourVehicle Controller");
        User userDetails = (User) session.getAttribute("userDetail");
        int statusCode = bookingVehicle.bookingVehicle(userDetails, modelName, phno, pickUpPlace, numberOfDays, amount, aadharNumber, startDate, endDate);
        if(statusCode == StatusCode.enterValidModelName){

            return new ApiResponse(StatusCode.enterValidModelName, StatusMsg.enterValidModelName);
        } else if (statusCode == StatusCode.failed) {

            return new ApiResponse(StatusCode.failed,StatusMsg.failed);
        } else if (statusCode == StatusCode.vehicleIsAlreadyTaken) {
            return new ApiResponse(StatusCode.vehicleIsAlreadyTaken,StatusMsg.vehicleIsAlreadyTaken);
        } else if (statusCode == StatusCode.lessAmount) {
            return new ApiResponse(StatusCode.lessAmount,StatusMsg.enteredLessAmount);
        } else if (statusCode == StatusCode.moreAmount) {
            return new ApiResponse(StatusCode.moreAmount,StatusMsg.enteredMoreAmount);
        } else if (statusCode == StatusCode.vehicleIsPreBooked) {
            return new ApiResponse(StatusCode.vehicleIsPreBooked, StatusMsg.vehicleIsPreBooked);
        } else{
            return new ApiResponse(StatusCode.Success,StatusMsg.Success);
        }
    }

    @GetMapping("/cancellationReason")
    public List<CancellationReasons> getCancelReasons(){

        return bookingVehicle.getCancellationReasons();
    }

    @RequestMapping("/cancelBooking")
    public ApiResponse cancelBooking(@RequestParam String vehicleNum, HttpSession session){

        User userDetails = (User) session.getAttribute("userDetail");
        int cancelled = bookingVehicle.cancelBooking(userDetails, vehicleNum);
        if(cancelled == StatusCode.failed){
            return new ApiResponse(StatusCode.failed, StatusMsg.failed);
        }
        return new ApiResponse(StatusCode.BookingCancelledSuccessfully, StatusMsg.BookingCancelledSuccessfully);
    }


    @PostMapping("/extendVehicleRide")
    public ApiResponse extendVehicleDate(@RequestParam String userName,
                                         @RequestParam String modelName, @RequestParam String phno, @RequestParam int numberOfDays,
                                         @RequestParam int amount,@RequestParam String aadharNumber, HttpSession session){

        User userDetails = (User) session.getAttribute("userDetail");
        log.info("Session ID in vehicleBooking: " + session.getId());
        log.info("UserDetail retrieved from session: " + userDetails);
       int statusCode = bookingVehicle.extendingVehicleForTheUser(userDetails,modelName,phno,numberOfDays,amount,aadharNumber);
       if(statusCode == StatusCode.inVaildAadharNumber){
           return new ApiResponse(StatusCode.inVaildAadharNumber, StatusMsg.inValidAadharNumber);
       } else if (statusCode == StatusCode.lessAmount) {
           return new ApiResponse(StatusCode.lessAmount,StatusMsg.enteredLessAmount);
       } else if (statusCode == StatusCode.moreAmount) {
           return new ApiResponse(StatusCode.moreAmount,StatusMsg.enteredMoreAmount);
       }else if (statusCode == StatusCode.failed) {
           return new ApiResponse(StatusCode.failed,StatusMsg.failed);
       } else if (statusCode == StatusCode.cannotExtendVehicle) {
           return new ApiResponse(StatusCode.cannotExtendVehicle, StatusMsg.cannotExtendVehicle);
       } else{
           return new ApiResponse(StatusCode.Success,StatusMsg.Success);

       }
//enddate calculate should change need to implement only when extendvehicleRide

    }


}

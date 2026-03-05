package com.coding.vehicle.scheduler;

import com.coding.vehicle.service.BookingService;
import com.coding.vehicle.service.BookingServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component
@EnableScheduling
public class vehicleRetainScheduler {

    @Autowired
    private BookingService bookingService;
    private static Logger log = Logger.getLogger(vehicleRetainScheduler.class.getName());
    @Scheduled(fixedRate = 420000) //every 7 min
    public void retainVehicleScheduler(){
        log.info("entered into retainVehicleScheduler");
        bookingService.bookPreBookedVehicle();
        bookingService.retainVehicle();
    }
}

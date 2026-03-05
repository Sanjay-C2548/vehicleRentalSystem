package com.coding.vehicle.controller;

import com.coding.vehicle.model.ReportsPojoModel;
import com.coding.vehicle.response.ApiResponse;
import com.coding.vehicle.service.BookingService;
import com.coding.vehicle.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.Map;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api")
public class ReportController {

    @Autowired
    private ReportService reportServiceImpl;


    private static Logger log = Logger.getLogger(ReportController.class.getName());

    @GetMapping("/getVehicleBookingReportDetails")
    public ResponseEntity<Map<Integer, ReportsPojoModel>> getVehicleBookingReports(@RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date startDate,
                                                   @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") Date endDate){

        return ResponseEntity.ok(reportServiceImpl.getBookingReportDetails(startDate, endDate));

    }
}

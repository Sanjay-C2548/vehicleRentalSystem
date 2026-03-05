package com.coding.vehicle.service;

import com.coding.vehicle.StatusMsg.StatusCode;
import com.coding.vehicle.dao.BookingRepository;
import com.coding.vehicle.model.BookingReportsModel;
import com.coding.vehicle.model.ReportsPojoModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService{
    @Autowired
    private BookingRepository bookingRepository;

    private static Logger log = Logger.getLogger(ReportServiceImpl.class.getName());

    @Override
    public Map<Integer, ReportsPojoModel> getBookingReportDetails(Date startDate, Date endDate){

        log.info("getting report details from: "+startDate +" to "+endDate);

        List<Object[]> listOfDetails = bookingRepository.getBookingDetailsForReport(startDate, endDate);
        BookingReportsModel reportsModel = null;
        ReportsPojoModel reportsPojo = new ReportsPojoModel();
//        List<BookingReportsModel> reportsList = new ArrayList<>();
        HashMap<Integer, ReportsPojoModel> bookingPojoReports = new HashMap<>();
        if(listOfDetails != null){
            List<BookingReportsModel> reportsList = listOfDetails.stream().map(reports -> new BookingReportsModel(((Integer) reports[0]),
            ((String) reports[1]),
            ((String) reports[2]),
            ((Date) reports[3]),
            ((Date) reports[4]),
            ((String) reports[5]),
            ((String) reports[6]),
            ((Boolean) reports[7]),
            ((String) reports[8]),
            ((Boolean) reports[9]))).collect(Collectors.toList());
//            for(Object[] reports: listOfDetails){
//                reportsModel = new BookingReportsModel();
//                reportsModel.setBookingId((Integer) reports[0]);
//                reportsModel.setUserName((String) reports[1]);
//                reportsModel.setModel((String) reports[2]);
//                reportsModel.setStartDate((Date) reports[3]);
//                reportsModel.setEndDate((Date) reports[4]);
//                reportsModel.setPickUpPlace((String) reports[5]);
//                reportsModel.setVehicleNum((String) reports[6]);
//                reportsModel.setStatus((Boolean) reports[7]);
//                reportsModel.setAadharNumber((String) reports[8]);
//                reportsModel.setPreBooked((Boolean) reports[9]);
//                reportsList.add(reportsModel);
//            }
            int totalSize = reportsList.size();
            if(!reportsList.isEmpty()){
                reportsPojo.setBookingReportsModels(reportsList);
                reportsPojo.setTotalList(totalSize);
                bookingPojoReports.put(StatusCode.RecordFoundSuccessfully, reportsPojo);
            }else{
                bookingPojoReports.put(StatusCode.NoRecordFound, reportsPojo);
            }

        }else{
            bookingPojoReports.put(StatusCode.NoRecordFound, reportsPojo);
        }
        return bookingPojoReports;
    }
}

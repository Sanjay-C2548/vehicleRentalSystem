package com.coding.vehicle.service;

import com.coding.vehicle.model.ReportsPojoModel;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Map;

@Service
public interface ReportService {

    public Map<Integer, ReportsPojoModel> getBookingReportDetails(Date startDate, Date endDate);
}

package com.coding.vehicle.service;

import com.coding.vehicle.StatusMsg.StatusCode;
import com.coding.vehicle.dao.BookingRepository;
import com.coding.vehicle.dao.VehicleRepository;
import com.coding.vehicle.entity.Booking;
import com.coding.vehicle.entity.User;
import com.coding.vehicle.entity.Vehicle;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private UserService userService;
    @Autowired
    private BookingRepository bookingRepository;
    private static Logger log = Logger.getLogger(VehicleServiceImpl.class.getName());

    @Autowired
    private SessionFactory sessionFactory;


    @Override
    public Vehicle addNewVehicle(Vehicle vehicle) {

        Vehicle addedNewVehicle = vehicleRepository.save(vehicle);
        log.info("inserted vehicle record in db: " + vehicle);
        return addedNewVehicle;
    }

    @Override
    public List<Vehicle> getVehicleList() {

        log.info("fetching all vehicel details: ");
        List<Vehicle> vehicleList = vehicleRepository.findAll();
        if (vehicleList.isEmpty()) {
            return null;
        }
        log.info("vehicleList: " + vehicleList);
        return vehicleList;
    }

    @Override
    public List<Vehicle> getVehicleListBasedOnModelName(String modelName) {

        log.info("getting vehicelList by modelName: " + modelName);
        List<Vehicle> vehicleList = vehicleRepository.findByModel(modelName);

        return !vehicleList.isEmpty() ? vehicleList : null;
    }

    @Override
    public int deleteVehicel(Vehicle vehicle, User userDetails) {

        log.info("entered into delete vehicle: " + vehicle);
        User user = userService.getUserDetails(userDetails.getUserName(), userDetails.getPassword());
        if (user == null) {
            log.info("userDetails not found from session: " + user);
            return StatusCode.userNotFoundInSession;
        }
        try {
            if (user.getRole().equals("admin")) {
//                Vehicle vehicles = vehicleRepository.findByvehicleId(vehicle.getVehicleId());
                Vehicle vehicles = vehicleRepository.findByvehicleNum(vehicle.getVehicleNum());
                if (vehicles != null) {
                    if (!vehicles.getAvailability().equals("taken")) {
                        List<Booking> vehicleBookingList = bookingRepository.findByVehicleId(vehicles.getVehicleId());
                        for (Booking deleteVehicle : vehicleBookingList) {
                            if (!deleteVehicle.isStatus()) {
                                log.info("vehicle is not booked going to delete the vehicleBooking Details: " + deleteVehicle);
                                bookingRepository.delete(deleteVehicle);
                            } else {
                                log.info("vehicle is booked can't delete this vehicle details");
                                return StatusCode.vehicleIsBooked;
                            }
                        }
                        vehicleRepository.delete(vehicles);
                        log.info("vehicle deleted successfully: " + vehicles.getVehicleNum());
                    } else {
                        return StatusCode.vehicleIsBooked;
                    }
                } else {
                    return StatusCode.vehicelNotFound;
                }
            } else {
                return StatusCode.userIsNotAdmin;
            }
        } catch (HibernateException exc) {
            log.info("getting hibernateException: " + exc);
            return StatusCode.failed;
        } catch (Exception e) {
            log.info("exception: " + e);
            return StatusCode.failed;
        }
        return StatusCode.Success;
    }

    @Override
    public Map<Integer,List<String>> getVehicelByModel(String modelName) {

        log.info("getting vehicle name by model through autoSuggestion : " + modelName);
        List<String> list = new ArrayList<>();
        Map<Integer, List<String>> modelMap = new HashMap<>();
        try {
            if (!modelName.isEmpty()) {
                Pageable limit = (Pageable) PageRequest.of(0, 10);
                List<String> listOfName = vehicleRepository.findVehicleByModelAutoSuggestion(modelName, limit);
                if (!listOfName.isEmpty()) {
                    list.addAll(listOfName);
                    modelMap.put(StatusCode.RecordFoundSuccessfully, list);
                } else {
                    modelMap.put(StatusCode.NoRecordFound, null);
                }
            }else{
                modelMap.put(StatusCode.NoRecordFound, null);
            }

        }catch (HibernateException e){
            log.info("hibernate exception occured: "+e);
        }catch (Exception ex){
            log.info("exception occured: "+ex);
        }
        return modelMap;
    }
}

//    @Override
//    public List<Vehicle> getVehicleList() {
//
//        Session session = sessionFactory.getCurrentSession();
//        List<Vehicle> vehicleList = null;
//        try{
//            Query<Vehicle> query =  session.createQuery("From vehicle",Vehicle.class);
//            log.info("fetching vehicle list by :"+query);
//             vehicleList = query.getResultList();
//            if(vehicleList == null || vehicleList.isEmpty()){
//                return vehicleList;
//            }
//        }catch (Exception e){
//            log.info("error occured while getting fetching the vehicle list :"+e.getMessage());
//            return vehicleList;
//        }
//        return vehicleList;
//    }


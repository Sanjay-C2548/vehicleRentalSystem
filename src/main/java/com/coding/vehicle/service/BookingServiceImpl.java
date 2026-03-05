package com.coding.vehicle.service;

import com.coding.vehicle.Constants.Constant;
import com.coding.vehicle.StatusMsg.StatusCode;
import com.coding.vehicle.dao.BookingRepository;
import com.coding.vehicle.dao.CancellationRepository;
import com.coding.vehicle.dao.VehicleRentalRepository;
import com.coding.vehicle.dao.VehicleRepository;
import com.coding.vehicle.entity.*;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import javax.persistence.Query;
import javax.transaction.Transactional;
import java.security.SecureRandom;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

@Service
public class BookingServiceImpl implements BookingService{

    @Autowired
   private BookingRepository bookingRepository;
    @Autowired
    private VehicleService vehicleService;
    @Autowired
    private VehicleRepository vehicleRepository;
    @Autowired
    private VehicleRentalRepository vehicleRentalRepository;

    @Autowired
    private CancellationRepository cancellationRepository;

    @Autowired
    private SessionFactory sessionFactory;
//    @Autowired
//    private SmsService smsService;
    private static Logger log = Logger.getLogger(BookingServiceImpl.class.getName());
    @Override
    public int bookingVehicle(User userDetails, String BikeName, String phno, String pickUpPlace,
                              int numberOfDays, int amount ,String aadharNumber, Date startDate, Date endDate) {

        Booking bookVehicle= null;
        Accountdetailsofvehiclerentalsystem parentChildAccountDetails = null;
        boolean vehicleSaved = false;
        try{
            List<Vehicle> vehicleList = vehicleService.getVehicleListBasedOnModelName(BikeName);
            if(!vehicleList.isEmpty()){
//                Vehicle vehicleDetails = vehicleList.get(0);
                boolean availability = false;
                bookVehicle = new Booking();
//                String otp = generateOtp();
//                smsService.sendsms(phno, otp);

                for (Vehicle vehicleDetails: vehicleList){
                    if(!vehicleDetails.getAvailability().equals("taken")){
                        boolean validated = checkVehicleIsPreBooked(vehicleDetails.getVehicleId(), startDate, endDate);
                        if(validated){
                            return StatusCode.vehicleIsPreBooked;
                        }
                        bookVehicle.setUser(userDetails);
                        bookVehicle.setVehicle(vehicleDetails);
                        if(startDate.after(new Date())){
                            log.info("going to prebooking the vehicle");
                            bookVehicle.setStartDate(startDate);
                            bookVehicle.setEndDate(endDate);
                            bookVehicle.setStatus(false);
                            bookVehicle.setPreBooked(true);
                        }else{
                            //calcate endDate based on number days
                            Date endDates = calculateEndDate(numberOfDays, new Date());
                            bookVehicle.setEndDate(endDates);
                            bookVehicle.setStartDate(new Date());
                            bookVehicle.setStatus(true);
                        }
                        bookVehicle.setPhno(phno);
                        bookVehicle.setPickUpPlace(pickUpPlace);
                        bookVehicle.setNumberOfDays(numberOfDays);

                        bookVehicle.setAadharNumber(aadharNumber);
                        log.info("vehicle validation is completed checking for amount ticket....");
                        int calculateActualAmount = numberOfDays * Integer.parseInt(vehicleDetails.getPricePerDay());
                        log.info("calculate Actual Amount based on number of days "+ calculateActualAmount+"for the vehicle model: "+vehicleDetails.getModel());
                        if(calculateActualAmount == amount){
                            Accountdetailsofvehiclerentalsystem accountDetail = vehicleRentalRepository.findByAccountNumber(Constant.accountNumber);
//                            Accountdetailsofvehiclerentalsystem accountDetail = getAdminParentAccountDetails(Constant.accountNumber);
                            log.info("getting accountNumber detail to save the amount");
                            accountDetail.setBalance(accountDetail.getBalance() + amount);

                            log.info("now going to entry the child(parentAccountId) data for accountdetailsofvehiclerentalsystem table");
                            parentChildAccountDetails = new Accountdetailsofvehiclerentalsystem();
                            parentChildAccountDetails.setAccountNumber(Constant.accountNumber);
                            parentChildAccountDetails.setAccountHolderName(accountDetail.getAccountHolderName());
                            parentChildAccountDetails.setUser(userDetails);
                            parentChildAccountDetails.setAccountdetailsofvehiclerentalsystem(accountDetail);
                            parentChildAccountDetails.setAmount(String.valueOf(amount));
                            Booking booked = bookingRepository.save(bookVehicle);
                            parentChildAccountDetails.setBookingId(booked);
                            vehicleRentalRepository.save(parentChildAccountDetails);
                            log.info("successfully child record as been inserted into Accountdetailsofvehiclerentalsystem");
                            vehicleRentalRepository.save(accountDetail);
                            log.info("amount got saved for the admin account number: "+accountDetail.getAccountNumber());

                            vehicleSaved = true;
                            log.info("updating the vehicle availability ");

                            if(startDate.after(new Date())){
                                vehicleDetails.setAvailability(vehicleDetails.getAvailability());
                            }else{
                                vehicleDetails.setAvailability("taken");
                            }
                            vehicleRepository.save(vehicleDetails);
                            availability = true;
                            break;
                        }else if (amount < calculateActualAmount){
                            return StatusCode.lessAmount;
                        }else{
                            return StatusCode.moreAmount;
                        }
                    }
                }
                if(!availability){
                    return StatusCode.vehicleIsAlreadyTaken;
                }
            }
            else{
                log.info("enter valid modelName");
                return StatusCode.enterValidModelName;
            }
        }catch (HibernateException ex){
            log.info("exception while inserting vehicle booking detail: "+ex.getMessage());
            return StatusCode.failed;
        }catch (Exception e){
            log.info("exception while booking vehicle: "+e.getMessage());
            return StatusCode.failed;
        }
        return vehicleSaved ? StatusCode.Success :StatusCode.failed;
    }

    @Override
    public Date calculateEndDate(int numberOfDays, Date currentDate) {

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(currentDate);
        calendar.add(Calendar.DAY_OF_MONTH, numberOfDays);
        log.info("calculated endDate: "+ calendar.getTime());

        return calendar.getTime();
    }
    @Override
    public String generateOtp(){

        int OTP_LENGTH = 6;
        SecureRandom random = new SecureRandom();
        StringBuilder otp = new StringBuilder();
        for (int i = 0; i < OTP_LENGTH; i++) {
            otp.append(random.nextInt(10));
        }
        return otp.toString();

    }

    @Override
    public void retainVehicle() {
        List<Booking> vehicleBookedList = bookingRepository.findAll();
        log.info("got the vehicleBookedList: "+vehicleBookedList);
        for (Booking vehicleBookedDetails: vehicleBookedList) {
            Date currentDate = new Date();
            if(vehicleBookedDetails.getEndDate().before(currentDate)){
                Vehicle vehicleDetails = vehicleRepository.findByvehicleId(vehicleBookedDetails.getVehicle().getVehicleId());
                if(vehicleDetails.getAvailability().equals("taken") && vehicleBookedDetails.isStatus()){
                    log.info("end date as got expired need to change the availability status for this vehicleId: "+vehicleBookedDetails.getVehicle().getVehicleId());
                    vehicleDetails.setAvailability("yes");
                    vehicleRepository.save(vehicleDetails);
                    log.info("updating status as false");
                    vehicleBookedDetails.setStatus(false);
                    vehicleBookedDetails.setPreBooked(false);
                    bookingRepository.save(vehicleBookedDetails);
                }

            }
        }

    }

    @Override
    public void bookPreBookedVehicle() {

        List<Booking> vehicleBookedList = bookingRepository.findAll();
        log.info("got the vehicleBookedList: "+vehicleBookedList);
        for (Booking vehicleBookedDetails: vehicleBookedList) {
            Date currentDate = new Date();
            if(vehicleBookedDetails.getPreBooked()){
                if(vehicleBookedDetails.getStartDate().before(currentDate)){
                    Vehicle vehicleDetails = vehicleRepository.findByvehicleId(vehicleBookedDetails.getVehicle().getVehicleId());
                    vehicleDetails.setAvailability("taken");
                    vehicleBookedDetails.setStatus(true);
                    bookingRepository.save(vehicleBookedDetails);
                    vehicleRepository.save(vehicleDetails);
                }
            }
        }

    }
    @Override
    public boolean checkVehicleIsPreBooked(int vehicleId, Date startDate, Date endDate){
        log.info("checking whether vehicle is preBooked or available: "+vehicleId);
        boolean validateVehiclePreBooked = false;
        List<Booking> bookingDetails = bookingRepository.findByVehicleId(vehicleId);
        for(Booking details : bookingDetails){
            if(details.getPreBooked() && !details.isStatus()){
                if(!(endDate.before(details.getStartDate()) || startDate.after(details.getEndDate()))){
                    log.info("vehicle is booked on that date");
                    validateVehiclePreBooked = true;
                    return validateVehiclePreBooked;
                }
            }
        }
        return validateVehiclePreBooked;
    }

    @Override
    public int extendingVehicleForTheUser(User userDetails, String modelName, String phno, int numberOfDays,
                                          int amount, String aadharNumber) {
//        List<Vehicle> vehicleList = vehicleService.getVehicleListBasedOnModelName(modelName);
//        List<Booking> bookingList = bookingRepository.findByUserId(userDetails.getUserId());
        try{
            List<Booking> bookingDetails = bookingRepository.findByAadharNumber(aadharNumber);
            boolean status = false;
            boolean updated = false;
            if(bookingDetails !=null) {
                for (Booking vehicelBookingDetails : bookingDetails){
                    if(vehicelBookingDetails.isStatus() || vehicelBookingDetails.getPreBooked()){
                        status = true;
                        log.info("calculate endDate based on numberDays");
                        Date caculatedEndDate = calculateEndDate(numberOfDays, vehicelBookingDetails.getEndDate());
                        if(vehicelBookingDetails.getPreBooked()){
                            vehicelBookingDetails.setStatus(false);
                        }else{
                            vehicelBookingDetails.setStatus(true);
                        }

                        vehicelBookingDetails.setNumberOfDays(vehicelBookingDetails.getNumberOfDays() + numberOfDays);
                        vehicelBookingDetails.setEndDate(caculatedEndDate);

                        log.info("getting vehicle details based on vehicleId :" + vehicelBookingDetails.getVehicle().getVehicleId());
                        Vehicle vehicleDetails = vehicleRepository.findByvehicleId(vehicelBookingDetails.getVehicle().getVehicleId());
                        if(vehicelBookingDetails.getPreBooked()){
                            vehicleDetails.setAvailability("yes");
                        }else{
                            vehicleDetails.setAvailability("taken");
                        }

                        log.info("vehicle validation is completed checking for amount ticket....");
                        int calculateActualAmount = numberOfDays * Integer.parseInt(vehicleDetails.getPricePerDay());
                        log.info("calculate Actual Amount based on number of days " + calculateActualAmount + "for the vehicle model: " + vehicleDetails.getModel());
                        if (calculateActualAmount == amount) {
                            Accountdetailsofvehiclerentalsystem accountDetail = vehicleRentalRepository.findByAccountNumber(Constant.accountNumber);
//                            Accountdetailsofvehiclerentalsystem accountDetail = getAdminParentAccountDetails(Constant.accountNumber);
                            if(accountDetail == null){
                                return StatusCode.failed;
                            }
                            log.info("getting accountNumber detail to save the amount");
                            accountDetail.setBalance(accountDetail.getBalance() + amount);
                            log.info("now updating the parentChildAccountId");
//                            boolean updated = updateParentChildAccountDetails(accountDetail, vehicelBookingDetails.getUser().getUserId(), String.valueOf(amount));
                            List<Object[]> details = vehicleRentalRepository.findAccountDetailsByParentAccountAndUser(accountDetail.getAccountId(), vehicelBookingDetails.getUser().getUserId());
                            log.info("result from the query :"+details);
                            int accountId = 0;
                            String existingAmount = null;
                            if(details != null){
                                for (Object[] result : details){
                                    log.info("result :"+result);
                                    accountId = (Integer) result[0];
                                    existingAmount = (String) result[1];
                                }
                                Accountdetailsofvehiclerentalsystem childAccountDetails = vehicleRentalRepository.findByAccountId(accountId);
                                childAccountDetails.setAmount(String.valueOf(Integer.parseInt(existingAmount)+amount));
                                vehicleRentalRepository.save(childAccountDetails);
                                log.info("child accountDetails updated successfully with the amount");
                                updated = true;
                            }else{
                                return StatusCode.failed;
                            }
                            if(updated){
                                vehicleRentalRepository.save(accountDetail);
                                vehicleRepository.save(vehicleDetails);
                                bookingRepository.save(vehicelBookingDetails);
                                log.info("amount got saved for the admin account number: " + accountDetail.getAccountNumber());
                            }else{
                                return StatusCode.failed;
                            }

                        } else if (amount < calculateActualAmount){
                            return StatusCode.lessAmount;
                        }else{
                            return StatusCode.moreAmount;
                        }
                    }
                }
                if(!status){
                    return StatusCode.cannotExtendVehicle;
                }
            }else{
                return StatusCode.inVaildAadharNumber;
            }
        }catch (HibernateException e){
            log.info(" exception through database validation:"+e.getMessage());
            return StatusCode.failed;
        }catch (Exception ex){
            log.info("got exception :"+ ex.getMessage());
            return StatusCode.failed;
        }

        return StatusCode.Success;
    }

    @Transactional
    @Override
    public boolean updateParentChildAccountDetails(Accountdetailsofvehiclerentalsystem accountdetailsofvehiclerentalsystem, int loggedInUserId, String amount) {

        log.info("entered into updateParentChildAccountDetails for the userId: "+loggedInUserId);
        Session session = sessionFactory.getCurrentSession();
        boolean updated = false;

        Query query =  session.createQuery("select advs.account_id,advs.amount from accountdetailsofvehiclerentalsystem advs join user us on advs.user_id = us.user_id \n" +
                "join booking b on us.user_id = b.user_id where advs.parent_account_id =: account_id and advs.user_id =: loggedInUserId and b.status = 1");
        query.setParameter("account_id",accountdetailsofvehiclerentalsystem.getAccountId());
        query.setParameter("loggedInUserId",loggedInUserId);
        log.info("query: "+query);
        Object[] details = (Object[]) query.getSingleResult();
        int accountId = 0;
        String existingAmount = null;
        log.info("result from the query :"+details);
        if(details != null){
             accountId = (int) details[0];
            existingAmount = (String) details[1];
            Accountdetailsofvehiclerentalsystem childAccountDetails = vehicleRentalRepository.findByAccountId(accountId);
            childAccountDetails.setAmount(existingAmount + amount);
            vehicleRentalRepository.save(childAccountDetails);
            log.info("child accountDetails updated successfully with the amount");
            updated = true;
        }else{
            return updated;
        }
        return updated;
    }

    @Transactional
    @Override
    public Accountdetailsofvehiclerentalsystem getAdminParentAccountDetails(String accountNumber){

        log.info("getting parentAccountDetails");
        Session session = sessionFactory.getCurrentSession();
        Query query = session.createQuery("from Accountdetailsofvehiclerentalsystem  where accountNumber = :accountNumber");
        query.setParameter("accountNumber", accountNumber);
        Accountdetailsofvehiclerentalsystem parentAccountDetails = (Accountdetailsofvehiclerentalsystem) query.getSingleResult();
        if (parentAccountDetails != null) {
            return parentAccountDetails;
        }else{
            return null;
        }
    }

    @Override
    public List<CancellationReasons> getCancellationReasons() {
        log.info("getting cancellation reasons");
        return cancellationRepository.findAll();
    }

    public int cancelBooking(User userDetails, String vehicleNum){
        log.info("canceling vehicle: "+vehicleNum);
        try{
            Vehicle vehicleDetails = vehicleRepository.findByvehicleNum(vehicleNum);
            List<Booking> bookingDetails = bookingRepository.getByUserIdAndVehicleId(userDetails.getUserId(), vehicleDetails.getVehicleId());
            for(Booking details : bookingDetails){
                if(details.getPreBooked() || details.isStatus()){
//                int hoursDiff = (int) ChronoUnit.HOURS.between(new Date().toInstant(), details.getStartDate().toInstant());
                    long diffInMillis  = details.getStartDate().getTime() - new Date().getTime();
                    long diffInHours = TimeUnit.MILLISECONDS.toHours(diffInMillis);
                    Accountdetailsofvehiclerentalsystem accountDetails = vehicleRentalRepository.getAccountDetailsByBookingId(details.getBookingId());
                    Accountdetailsofvehiclerentalsystem parentAccountDetails = vehicleRentalRepository.findByAccountNumber(Constant.accountNumber);
                    if(diffInHours > 24){ //return full amount
                        parentAccountDetails.setBalance(parentAccountDetails.getBalance()-Integer.parseInt(accountDetails.getAmount()));
                        accountDetails.setAmount(null);
                        accountDetails.setBookingCancelled(true);

                    }else if(diffInHours > 0 && diffInHours < 24){  //half amount
                        double halfAmount = Integer.parseInt(accountDetails.getAmount()) * 0.5;
                        parentAccountDetails.setBalance(parentAccountDetails.getBalance() - (int) halfAmount);
                        accountDetails.setAmount(String.valueOf((int)halfAmount));
                        accountDetails.setBookingCancelled(true);
                    }else{
                        accountDetails.setBookingCancelled(true);
                    }
                    details.setStatus(false);
                    details.setPreBooked(false);
                    vehicleDetails.setAvailability("yes");
                    log.info("saving the details into db");
                    vehicleRentalRepository.save(accountDetails);
                    vehicleRentalRepository.save(parentAccountDetails);
                    bookingRepository.save(details);
                    vehicleRepository.save(vehicleDetails);

                }
            }
            return StatusCode.BookingCancelledSuccessfully;
        }catch (HibernateException e){
            log.info("exception occur while doing db operation" + e);
            return StatusCode.failed;
        }catch (Exception ex){
            log.info("exception :"+ex);
            return StatusCode.failed;
        }


    }

}

package com.coding.vehicle.dao;

import com.coding.vehicle.entity.Booking;
import org.omg.PortableInterceptor.INACTIVE;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer > {

//    @Query(value ="select * from booking where user_id =: userId and status=1")
//    List<Booking> findByUserId(@Param("userId") int userId);

    List<Booking> findByAadharNumber(String aadharNumber);
    @Query("SELECT b FROM Booking b WHERE b.vehicle.vehicleId = :vehicleId")
    List<Booking> findByVehicleId(@Param("vehicleId") int vehicleId);
    @Query("SELECT b FROM Booking b WHERE b.user.userId = :userId and b.vehicle.vehicleId = :vehicleId")
    List<Booking> getByUserIdAndVehicleId(@Param("userId") int userId, @Param("vehicleId") int vehicleId);

    @Query("SELECT b.bookingId, b.user.userName, b.vehicle.model, b.startDate, b.endDate, b.pickUpPlace, b.vehicle.vehicleNum, b.status, b.aadharNumber, b.preBooked " +
            "FROM Booking b " +
            "WHERE b.startDate BETWEEN :startDate AND :endDate")
    List<Object[]> getBookingDetailsForReport(@Param("startDate") Date startDate, @Param("endDate") Date endDate);



}

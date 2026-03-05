package com.coding.vehicle.dao;

import com.coding.vehicle.entity.Accountdetailsofvehiclerentalsystem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRentalRepository extends JpaRepository<Accountdetailsofvehiclerentalsystem, Integer> {

    @Query(value = "SELECT * FROM accountdetailsofvehiclerentalsystem WHERE account_number = :accountNumber and parent_account_id is NULL", nativeQuery = true)
    Accountdetailsofvehiclerentalsystem findByAccountNumber(String accountNumber);
    Accountdetailsofvehiclerentalsystem findByAccountId(int accountId);

    @Query("SELECT advs.accountId, advs.amount " +
            "FROM Accountdetailsofvehiclerentalsystem advs " +
            "JOIN advs.user us " +
            "JOIN Booking b ON us.userId = b.user.userId " +
            "WHERE advs.accountdetailsofvehiclerentalsystem.accountId = :accountId " +
            "AND advs.user.userId = :loggedInUserId " +
            "AND (b.status = 1 or b.preBooked = 1)")
    List<Object[]> findAccountDetailsByParentAccountAndUser(@Param("accountId") Integer accountId,
                                                            @Param("loggedInUserId") Integer loggedInUserId);
    @Query(value = "SELECT * FROM accountdetailsofvehiclerentalsystem WHERE bookingid = :bookingId", nativeQuery = true)
    Accountdetailsofvehiclerentalsystem getAccountDetailsByBookingId(int bookingId);

}

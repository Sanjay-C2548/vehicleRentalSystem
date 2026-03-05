package com.coding.vehicle.service;

import com.coding.vehicle.Constants.Constant;
import com.coding.vehicle.StatusMsg.StatusCode;
import com.coding.vehicle.dao.BookingRepository;
import com.coding.vehicle.dao.VehicleRentalRepository;
import com.coding.vehicle.dao.VehicleRepository;
import com.coding.vehicle.entity.Accountdetailsofvehiclerentalsystem;
import com.coding.vehicle.entity.Booking;
import com.coding.vehicle.entity.User;
import com.coding.vehicle.entity.Vehicle;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class BookingServiceImplTest {
    @InjectMocks
    private BookingServiceImpl bookingService;

    @Mock
    private VehicleRepository vehicleRepository;

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private VehicleRentalRepository vehicleRentalRepository;

    @Mock
    private Logger log;

    @Test
    void cancelBooking_FullRefund_Success() {
        // Arrange
        String vehicleNum = "MH01AB1234";
        User user = new User();
        user.setUserId(1);

        Vehicle vehicle = new Vehicle();
        vehicle.setVehicleId(101);
        vehicle.setAvailability("no");

        Booking booking = new Booking();
        booking.setBookingId(202);
        booking.setUser(user);
        booking.setVehicle(vehicle);
        booking.setPreBooked(true);
        booking.setStatus(true);
        booking.setStartDate(Date.from(Instant.now().plus(2, ChronoUnit.DAYS))); // >24 hrs from now

        Accountdetailsofvehiclerentalsystem accountDetails = new Accountdetailsofvehiclerentalsystem();
        accountDetails.setAmount("1000");

        Accountdetailsofvehiclerentalsystem parentAccount = new Accountdetailsofvehiclerentalsystem();
        parentAccount.setAccountNumber("MAIN123");
        parentAccount.setBalance(5000);
//        List<Booking> getUserAndVehicle(User user, Vehicle vehicle);
        when(vehicleRepository.findByvehicleNum(vehicleNum)).thenReturn(vehicle);
        when(bookingRepository.getByUserIdAndVehicleId(user.getUserId(), vehicle.getVehicleId())).thenReturn(Arrays.asList(booking));
        when(vehicleRentalRepository.getAccountDetailsByBookingId(202)).thenReturn(accountDetails);
        when(vehicleRentalRepository.findByAccountNumber(Constant.accountNumber)).thenReturn(parentAccount);

        // Act
        int result = bookingService.cancelBooking(user, vehicleNum);

        // Assert
        assertEquals(StatusCode.BookingCancelledSuccessfully, result);
        assertEquals(4000, parentAccount.getBalance());
        assertNull(accountDetails.getAmount());
        assertTrue(accountDetails.isBookingCancelled());
        assertFalse(booking.getPreBooked());
        assertFalse(booking.isStatus());
        assertEquals("yes", vehicle.getAvailability());

        // Verify DB saves
        verify(vehicleRentalRepository).save(accountDetails);
        verify(vehicleRentalRepository).save(parentAccount);
        verify(bookingRepository).save(booking);
        verify(vehicleRepository).save(vehicle);
    }
}

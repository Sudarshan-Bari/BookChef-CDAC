package com.bookchef.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookchef.entity.Booking;
import com.bookchef.enums.BookingStatus;

public interface BookingRepository
        extends JpaRepository<Booking, Long> {

    List<Booking> findByCustomerId(Long customerId);

    List<Booking> findByChefId(Long chefId);

    List<Booking> findByCustomerIdAndStatus(
            Long customerId,
            BookingStatus status);

    List<Booking> findByChefIdAndStatus(
            Long chefId,
            BookingStatus status);

    List<Booking> findByChefIdAndBookingDate(
            Long chefId,
            LocalDate bookingDate);
}
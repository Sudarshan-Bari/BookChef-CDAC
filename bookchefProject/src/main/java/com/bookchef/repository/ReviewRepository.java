package com.bookchef.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookchef.entity.Review;

public interface ReviewRepository
        extends JpaRepository<Review, Long> {

    Optional<Review> findByBookingId(Long bookingId);

    List<Review> findByBookingChefId(Long chefId);

    boolean existsByBookingId(Long bookingId);
}
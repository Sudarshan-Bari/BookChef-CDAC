package com.bookchef.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookchef.entity.ChefPayout;
import com.bookchef.enums.PayoutStatus;

public interface ChefPayoutRepository
        extends JpaRepository<ChefPayout, Long> {

    List<ChefPayout> findByChefId(Long chefId);

    List<ChefPayout> findByChefIdAndPayoutStatus(
            Long chefId,
            PayoutStatus payoutStatus);

    Optional<ChefPayout> findByBookingId(Long bookingId);
}
package com.bookchef.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookchef.entity.ChefAvailability;

public interface ChefAvailabilityRepository
        extends JpaRepository<ChefAvailability, Long> {

    List<ChefAvailability> findByChefIdAndAvailableDate(
            Long chefId,
            LocalDate availableDate);

    List<ChefAvailability> findByChefIdAndAvailableDateBetween(
            Long chefId,
            LocalDate startDate,
            LocalDate endDate);
}
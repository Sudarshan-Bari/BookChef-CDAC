package com.bookchef.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookchef.entity.Cuisine;

public interface CuisineRepository
        extends JpaRepository<Cuisine, Long> {

    Optional<Cuisine> findByCuisineNameIgnoreCase(String cuisineName);

    boolean existsByCuisineNameIgnoreCase(String cuisineName);
}
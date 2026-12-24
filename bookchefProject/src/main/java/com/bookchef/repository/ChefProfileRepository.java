package com.bookchef.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookchef.entity.ChefProfile;
import com.bookchef.enums.ChefApprovalStatus;

public interface ChefProfileRepository
        extends JpaRepository<ChefProfile, Long> {

    List<ChefProfile> findByApprovalStatus(
            ChefApprovalStatus approvalStatus);

    List<ChefProfile> findByCityIgnoreCaseAndApprovalStatus(
            String city,
            ChefApprovalStatus approvalStatus);

    List<ChefProfile> findByUserId(Long userId);
}
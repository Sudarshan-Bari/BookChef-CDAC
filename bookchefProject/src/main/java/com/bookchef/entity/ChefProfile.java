
package com.bookchef.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.bookchef.enums.ChefApprovalStatus;
import com.bookchef.enums.LinkedAccountStatus;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "chef_profiles")
@Getter
@Setter
@NoArgsConstructor
public class ChefProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private Integer experience;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal hourlyRate;

    private String profileImageUrl;

    private String country;
    private String state;
    private String city;
    private String area;
    private String pincode;

    private Double latitude;
    private Double longitude;

    private Integer serviceRadius;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ChefApprovalStatus approvalStatus =
            ChefApprovalStatus.PENDING;

    private String razorpayLinkedAccountId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LinkedAccountStatus linkedAccountStatus =
            LinkedAccountStatus.NOT_STARTED;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "chef")
    private java.util.List<ChefAvailability> availabilities;

    @OneToMany(mappedBy = "chef")
    private java.util.List<Booking> bookings;

    @OneToMany(mappedBy = "chef")
    private java.util.List<ChefPayout> payouts;

    @ManyToMany
    @JoinTable(
        name = "chef_cuisine",
        joinColumns = @JoinColumn(name = "chef_id"),
        inverseJoinColumns = @JoinColumn(name = "cuisine_id")
    )
    private Set<Cuisine> cuisines = new HashSet<>();

    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    public void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}

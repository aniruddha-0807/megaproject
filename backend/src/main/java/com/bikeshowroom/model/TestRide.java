package com.bikeshowroom.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "test_rides")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TestRide {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long testRideId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "bike_id")
    private Bike bike;

    private LocalDateTime preferredDate;

    private String status;
}

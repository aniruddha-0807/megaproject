package com.bikeshowroom.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "job_cards")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobCardId;

    @OneToOne
    @JoinColumn(name = "service_booking_id")
    private ServiceBooking serviceBooking;

    @ManyToOne
    @JoinColumn(name = "mechanic_id")
    private Employee mechanic;

    @OneToMany(mappedBy = "jobCard", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<JobCardPart> sparePartsUsed;

    private String serviceList; // comma-separated or JSON text

    private Double laborCharges;

    private Double totalAmount;

    private Boolean closed;
}

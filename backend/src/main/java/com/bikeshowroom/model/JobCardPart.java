package com.bikeshowroom.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "job_card_parts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobCardPart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "job_card_id")
    private JobCard jobCard;

    @ManyToOne
    @JoinColumn(name = "part_id")
    private SparePart sparePart;

    private Integer quantity;

    private Double lineTotal;
}

package com.bikeshowroom.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "spare_parts")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SparePart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long partId;

    private String partName;

    private Double price;

    private Integer stockQuantity;
}

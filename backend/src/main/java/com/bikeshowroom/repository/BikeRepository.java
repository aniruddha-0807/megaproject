package com.bikeshowroom.repository;

import com.bikeshowroom.model.Bike;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BikeRepository extends JpaRepository<Bike, Long> {
    List<Bike> findByBrandContainingIgnoreCase(String brand);
    List<Bike> findByModelNameContainingIgnoreCase(String modelName);
}

package com.bikeshowroom.service;

import com.bikeshowroom.dto.BikeDto;

import java.util.List;

public interface BikeService {
    BikeDto addBike(BikeDto dto);
    BikeDto updateBike(Long id, BikeDto dto);
    void deleteBike(Long id);
    BikeDto getBikeById(Long id);
    List<BikeDto> getAllBikes(String search, String brand);
    BikeDto updateStock(Long id, int newQuantity);
}

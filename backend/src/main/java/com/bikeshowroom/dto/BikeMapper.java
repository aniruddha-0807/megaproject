package com.bikeshowroom.dto;

import com.bikeshowroom.model.Bike;

public class BikeMapper {

    public static BikeDto toDto(Bike bike) {
        BikeDto dto = new BikeDto();
        dto.setBikeId(bike.getBikeId());
        dto.setModelName(bike.getModelName());
        dto.setBrand(bike.getBrand());
        dto.setEngineCapacity(bike.getEngineCapacity());
        dto.setPrice(bike.getPrice());
        dto.setOnRoadPrice(bike.getOnRoadPrice());
        dto.setColorOptions(bike.getColorOptions());
        dto.setStockQuantity(bike.getStockQuantity());
        return dto;
    }

    public static Bike toEntity(BikeDto dto) {
        Bike bike = new Bike();
        bike.setBikeId(dto.getBikeId());
        bike.setModelName(dto.getModelName());
        bike.setBrand(dto.getBrand());
        bike.setEngineCapacity(dto.getEngineCapacity());
        bike.setPrice(dto.getPrice());
        bike.setOnRoadPrice(dto.getOnRoadPrice());
        bike.setColorOptions(dto.getColorOptions());
        bike.setStockQuantity(dto.getStockQuantity());
        return bike;
    }
}

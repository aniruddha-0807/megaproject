package com.bikeshowroom.service.impl;

import com.bikeshowroom.dto.BikeDto;
import com.bikeshowroom.dto.BikeMapper;
import com.bikeshowroom.model.Bike;
import com.bikeshowroom.repository.BikeRepository;
import com.bikeshowroom.service.BikeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BikeServiceImpl implements BikeService {

    private final BikeRepository bikeRepository;

    public BikeServiceImpl(BikeRepository bikeRepository) {
        this.bikeRepository = bikeRepository;
    }

    @Override
    public BikeDto addBike(BikeDto dto) {
        Bike saved = bikeRepository.save(BikeMapper.toEntity(dto));
        return BikeMapper.toDto(saved);
    }

    @Override
    public BikeDto updateBike(Long id, BikeDto dto) {
        Bike existing = bikeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Bike not found"));
        existing.setModelName(dto.getModelName());
        existing.setBrand(dto.getBrand());
        existing.setEngineCapacity(dto.getEngineCapacity());
        existing.setPrice(dto.getPrice());
        existing.setOnRoadPrice(dto.getOnRoadPrice());
        existing.setColorOptions(dto.getColorOptions());
        existing.setStockQuantity(dto.getStockQuantity());
        return BikeMapper.toDto(bikeRepository.save(existing));
    }

    @Override
    public void deleteBike(Long id) {
        bikeRepository.deleteById(id);
    }

    @Override
    public BikeDto getBikeById(Long id) {
        return bikeRepository.findById(id)
            .map(BikeMapper::toDto)
            .orElseThrow(() -> new RuntimeException("Bike not found"));
    }

    @Override
    public List<BikeDto> getAllBikes(String search, String brand) {
        List<Bike> bikes;
        if (brand != null && !brand.isBlank()) {
            bikes = bikeRepository.findByBrandContainingIgnoreCase(brand);
        } else if (search != null && !search.isBlank()) {
            bikes = bikeRepository.findByModelNameContainingIgnoreCase(search);
        } else {
            bikes = bikeRepository.findAll();
        }
        return bikes.stream().map(BikeMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public BikeDto updateStock(Long id, int newQuantity) {
        Bike bike = bikeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Bike not found"));
        bike.setStockQuantity(newQuantity);
        return BikeMapper.toDto(bikeRepository.save(bike));
    }
}

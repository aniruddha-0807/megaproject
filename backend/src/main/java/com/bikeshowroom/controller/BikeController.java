package com.bikeshowroom.controller;

import com.bikeshowroom.dto.BikeDto;
import com.bikeshowroom.service.BikeService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bikes")
@CrossOrigin
public class BikeController {

    private final BikeService bikeService;

    public BikeController(BikeService bikeService) {
        this.bikeService = bikeService;
    }

    @GetMapping
    public List<BikeDto> getAll(@RequestParam(required = false) String search,
                                @RequestParam(required = false) String brand) {
        return bikeService.getAllBikes(search, brand);
    }

    @GetMapping("/{id}")
    public BikeDto getById(@PathVariable Long id) {
        return bikeService.getBikeById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public BikeDto create(@RequestBody BikeDto dto) {
        return bikeService.addBike(dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public BikeDto update(@PathVariable Long id, @RequestBody BikeDto dto) {
        return bikeService.updateBike(id, dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        bikeService.deleteBike(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}/stock")
    public BikeDto updateStock(@PathVariable Long id, @RequestParam int quantity) {
        return bikeService.updateStock(id, quantity);
    }
}

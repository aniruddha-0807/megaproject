package com.bikeshowroom.dto;

import lombok.Data;

@Data
public class BikeDto {
    private Long bikeId;
    private String modelName;
    private String brand;
    private Integer engineCapacity;
    private Double price;
    private Double onRoadPrice;
    private String colorOptions;
    private Integer stockQuantity;

    // Explicit getters/setters for Lombok fallback
    public Long getBikeId() { return bikeId; }
    public void setBikeId(Long bikeId) { this.bikeId = bikeId; }
    public String getModelName() { return modelName; }
    public void setModelName(String modelName) { this.modelName = modelName; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public Integer getEngineCapacity() { return engineCapacity; }
    public void setEngineCapacity(Integer engineCapacity) { this.engineCapacity = engineCapacity; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Double getOnRoadPrice() { return onRoadPrice; }
    public void setOnRoadPrice(Double onRoadPrice) { this.onRoadPrice = onRoadPrice; }
    public String getColorOptions() { return colorOptions; }
    public void setColorOptions(String colorOptions) { this.colorOptions = colorOptions; }
    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
}

package com.nwt.wastecollectionmanagement.dto;

import jakarta.validation.constraints.*;

import java.util.List;

public class TruckDTO {

    private Long id;
    @NotNull(message = "Truck's capacity must be provided")
    private Float capacity;
    @NotBlank(message = "Truck can't be registered without license plates")
    private String licensePlate;
    private Long carrierId;
    private List<WasteCollectionDTO> wasteCollectionDTOS;

    public TruckDTO(Long id, Float capacity, String licensePlate, Long carrierId) {
        this.id = id;
        this.capacity = capacity;
        this.licensePlate = licensePlate;
        this.carrierId = carrierId;
    }

    protected TruckDTO() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Float getCapacity() {
        return capacity;
    }

    public void setCapacity(Float capacity) {
        this.capacity = capacity;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public Long getCarrierId() {
        return carrierId;
    }

    public void setCarrierId(Long carrierId) {
        this.carrierId = carrierId;
    }

    public List<WasteCollectionDTO> getWasteCollectionDTOS() {
        return wasteCollectionDTOS;
    }

    public void setWasteCollectionDTOS(List<WasteCollectionDTO> wasteCollectionDTOS) {
        this.wasteCollectionDTOS = wasteCollectionDTOS;
    }
}

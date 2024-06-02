package com.nwt.containermanagement.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;

public class ContainerDTO
{
    private Long id;
    @NotBlank(message = "Address is required")
    private String address;
    @PositiveOrZero(message = "Capacity must be zero or positive")
    private int capacity;
    @Min(value = 0, message = "Occupancy must be between 0 and 100")
    @Max(value = 100, message = "Occupancy must be between 0 and 100")
    private int occupancy;
    private Long companyId;
    private Long typeId;
    private List<ProductDTO> products;
    private int status;

    protected ContainerDTO() {}

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public ContainerDTO(Long id, String address, int capacity, int occupancy, Long companyId, Long typeId, int status) {
        this.id = id;
        this.address = address;
        this.capacity = capacity;
        this.occupancy = occupancy;
        this.companyId = companyId;
        this.typeId = typeId;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getOccupancy() {
        return occupancy;
    }

    public void setOccupancy(int occupancy) {
        this.occupancy = occupancy;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public Long getTypeId() {
        return typeId;
    }

    public void setTypeId(Long typeId) {
        this.typeId = typeId;
    }

    public List<ProductDTO> getProducts() {
        return products;
    }

    public void setProducts(List<ProductDTO> products) {
        this.products = products;
    }
}

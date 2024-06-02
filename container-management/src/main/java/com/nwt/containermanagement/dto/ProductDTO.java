package com.nwt.containermanagement.dto;

import com.nwt.containermanagement.model.ProductType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class ProductDTO {
    private Long id;
    @NotBlank(message = "Name is required")
    private String name;
    @PositiveOrZero(message = "Quantity must be zero or positive")
    private int quantity;
    @PositiveOrZero(message = "Mass must be zero or positive")
    private float mass;
    private Long typeId;
    private Long containerId;


    protected ProductDTO() {}
    public ProductDTO(Long id, String name, int quantity, float mass, Long typeId, Long containerId) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.mass = mass;
        this.typeId = typeId;
        this.containerId = containerId;
    }

    public Long getContainerId() {
        return containerId;
    }

    public void setContainerId(Long containerId) {
        this.containerId = containerId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public float getMass() {
        return mass;
    }

    public void setMass(float mass) {
        this.mass = mass;
    }

    public Long getTypeId() {
        return typeId;
    }

    public void setTypeId(Long typeId) {
        this.typeId = typeId;
    }
}

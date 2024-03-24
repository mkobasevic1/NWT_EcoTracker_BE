package com.nwt.containermanagement.dto;

import com.nwt.containermanagement.model.ProductType;

public class ProductDTO {
    private Long id;
    private String name;
    private int quantity;
    private float mass;
    private Long typeId;

    protected ProductDTO() {}
    public ProductDTO(Long id, String name, int quantity, float mass, Long typeId) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.mass = mass;
        this.typeId = typeId;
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

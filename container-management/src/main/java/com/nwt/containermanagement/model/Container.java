package com.nwt.containermanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

import java.util.List;

@Entity
public class Container {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;
    @NotBlank(message = "Address is required")
    private String address;
    @PositiveOrZero(message = "Capacity must be zero or positive")
    private int capacity;
    @Min(value = 0, message = "Occupancy must be between 0 and 100")
    @Max(value = 100, message = "Occupancy must be between 0 and 100")
    private int occupancy;

    @ManyToOne
    @JoinColumn(name = "type_id")
    private ProductType type;

    private String companyId;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "container")
    private List<Product> products;

    // Constructors, getters, and setters

    protected Container() {
    }

    public Container(String address, int capacity, int occupancy, ProductType type, String companyId, List<Product> products) {
        this.address = address;
        this.capacity = capacity;
        this.occupancy = occupancy;
        this.type = type;
        this.companyId = companyId;
        this.products = products;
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

    public ProductType getType() {
        return type;
    }

    public void setType(ProductType type) {
        this.type = type;
    }

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}

package com.nwt.wastecollectionmanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
public class Truck {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "Truck's capacity must be provided")
    private Float capacity;
    @NotBlank(message = "Truck can't be registered without license plates")
    private String licensePlate;

    @Column(name = "carrier_id")
    private Long carrierId; // Assuming carrierId is the foreign key from another microservice

    public List<WasteCollection> getWasteCollections() {
        return wasteCollections;
    }

    public void setWasteCollections(List<WasteCollection> wasteCollections) {
        this.wasteCollections = wasteCollections;
    }

    @OneToMany(mappedBy = "truck", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<WasteCollection> wasteCollections;

    // Constructors, getters, and setters
    protected Truck() {};

    public Truck(Float capacity, String licensePlate, Long carrierId, List<WasteCollection> wasteCollections) {
        this.capacity = capacity;
        this.licensePlate = licensePlate;
        this.carrierId = carrierId;
        this.wasteCollections = wasteCollections;
    }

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
}

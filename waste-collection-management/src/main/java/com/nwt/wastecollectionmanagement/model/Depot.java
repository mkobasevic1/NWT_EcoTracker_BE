package com.nwt.wastecollectionmanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
public class Depot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "Capacity should be provided")
    private Float capacity;
    private String city;
    @NotBlank(message = "Address cannot be blank")
    private String address;
    @Min(value = 0, message = "Occupancy must be between 0 and 100")
    @Max(value = 100, message = "Occupancy must be between 0 and 100")
    private Integer occupancy;

    public List<WasteCollection> getWasteCollections() {
        return wasteCollections;
    }

    public void setWasteCollections(List<WasteCollection> wasteCollections) {
        this.wasteCollections = wasteCollections;
    }

    @OneToMany(mappedBy = "depot", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<WasteCollection> wasteCollections;

    // Constructors, getters, and setters
    protected Depot(){};

    public Depot(Float capacity, String city, String address, Integer occupancy) {
        this.capacity = capacity;
        this.city = city;
        this.address = address;
        this.occupancy = occupancy;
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

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getOccupancy() {
        return occupancy;
    }

    public void setOccupancy(Integer occupancy) {
        this.occupancy = occupancy;
    }
}

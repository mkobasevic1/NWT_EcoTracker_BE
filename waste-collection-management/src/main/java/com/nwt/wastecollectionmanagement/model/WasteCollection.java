package com.nwt.wastecollectionmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

@Entity
public class WasteCollection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Waste collection date must be provided")
    @Temporal(TemporalType.TIMESTAMP)
    private Date date;

    @ManyToOne
    @JoinColumn(name = "depot_id")
    private Depot depot;

    @ManyToOne
    @JoinColumn(name = "truck_id")
    private Truck truck;

    @Min(message = "Mass have to bee greater than 0", value = 0L)
    @Column(name = "collection_mass")
    private Float collectionMass;

    @Min(message = "Status can only be 0 or 1", value = 0)
    @Column(name = "status")
    private int status;
    // Constructors, getters, and setters

    protected WasteCollection(){};

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public WasteCollection(Date date, Depot depot, Truck truck, Float collectionMass, int status) {
        this.date = date;
        this.depot = depot;
        this.truck = truck;
        this.collectionMass = collectionMass;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Depot getDepotId() {
        return depot;
    }

    public void setDepotId(Depot depot) {
        this.depot = depot;
    }

    public Truck getTruckId() {
        return truck;
    }

    public void setTruckId(Truck truck) {
        this.truck = truck;
    }

    public Float getCollectionMass() {
        return collectionMass;
    }

    public void setCollectionMass(Float collectionMass) {
        this.collectionMass = collectionMass;
    }
}

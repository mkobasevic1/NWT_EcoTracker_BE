package com.nwt.wastecollectionmanagement.dto;

import java.util.Date;

public class WasteCollectionDTO {
    private Long id;
    private Date date;
    private Long depotId;
    private Long truckId;
    private Float collectionMass;

    private int status;

    // Constructors, getters, and setters


    public WasteCollectionDTO(Long id, Date date, Long depotId, Long truckId, Float collectionMass, int status) {
        this.id = id;
        this.date = date;
        this.depotId = depotId;
        this.truckId = truckId;
        this.collectionMass = collectionMass;
        this.status = status;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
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

    public Long getDepotId() {
        return depotId;
    }

    public void setDepotId(Long depotId) {
        this.depotId = depotId;
    }

    public Long getTruckId() {
        return truckId;
    }

    public void setTruckId(Long truckId) {
        this.truckId = truckId;
    }

    public Float getCollectionMass() {
        return collectionMass;
    }

    public void setCollectionMass(Float collectionMass) {
        this.collectionMass = collectionMass;
    }
}

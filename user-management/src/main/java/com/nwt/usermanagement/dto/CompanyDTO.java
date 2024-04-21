package com.nwt.usermanagement.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class CompanyDTO {
    private Long id;

    @NotBlank(message = "User id is required")
    private Long userId;
    private String description;
    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "Address is required")
    private String address;
    @PositiveOrZero(message = "Container count must be zero or positive")
    @Min(value = 1, message = "Container count must be between 1 and 50")
    @Max(value = 50, message = "Container count must be between 1 and 50")
    private int containerCount;

    protected CompanyDTO() {}

    public CompanyDTO(Long userId, String description, String name, String address, int containerCount) {
        this.userId = userId;
        this.description = description;
        this.name = name;
        this.address = address;
        this.containerCount = containerCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getContainerCount() {
        return containerCount;
    }

    public void setContainerCount(int containerCount) {
        this.containerCount = containerCount;
    }
}


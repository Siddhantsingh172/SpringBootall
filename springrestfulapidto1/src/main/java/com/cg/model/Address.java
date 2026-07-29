package com.cg.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;

@Embeddable
public class Address {

    @NotBlank(message = "House address required")
    private String houseAdd;

    @NotBlank(message = "City required")
    private String city;

    @NotBlank(message = "Pincode required")
    private String pincode;

    // Getters and Setters
    public String getHouseAdd() { return houseAdd; }
    public void setHouseAdd(String houseAdd) { this.houseAdd = houseAdd; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
}
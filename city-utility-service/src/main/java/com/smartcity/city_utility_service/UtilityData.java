package com.smartcity.city_utility_service;

import jakarta.persistence.*;

@Entity
public class UtilityData {
    @Id
    private String citizenId; // ID is the Citizen ID for simplicity
    private String energyUsage;
    private String waterUsage;
    private boolean isPaid; // New feature!

    public UtilityData() {
    }

    public UtilityData(String id, String energy, String water) {
        this.citizenId = id;
        this.energyUsage = energy;
        this.waterUsage = water;
        this.isPaid = false;
    }

    // Getters and Setters
    public String getCitizenId() {
        return citizenId;
    }

    public String getEnergyUsage() {
        return energyUsage;
    }

    public String getWaterUsage() {
        return waterUsage;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void setPaid(boolean paid) {
        isPaid = paid;
    }
}

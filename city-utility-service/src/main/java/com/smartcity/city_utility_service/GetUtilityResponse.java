package com.smartcity.city_utility_service;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
        "energyUsage",
        "waterUsage"
})
@XmlRootElement(name = "GetUtilityResponse", namespace = "http://smartcity.com/utility/schemas")
public class GetUtilityResponse {
    @XmlElement(namespace = "http://smartcity.com/utility/schemas", required = true)
    protected String energyUsage;

    @XmlElement(namespace = "http://smartcity.com/utility/schemas", required = true)
    protected String waterUsage;

    // Setters and Getters
    public String getEnergyUsage() {
        return energyUsage;
    }

    public void setEnergyUsage(String value) {
        this.energyUsage = value;
    }

    public String getWaterUsage() {
        return waterUsage;
    }

    public void setWaterUsage(String value) {
        this.waterUsage = value;
    }
}

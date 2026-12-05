package com.smartcity.city_utility_service;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "PayUtilityRequest", namespace = "http://smartcity.com/utility/schemas")
public class PayUtilityRequest {
    @XmlElement(namespace = "http://smartcity.com/utility/schemas")
    private String citizenId;

    public String getCitizenId() {
        return citizenId;
    }

    public void setCitizenId(String id) {
        this.citizenId = id;
    }

}

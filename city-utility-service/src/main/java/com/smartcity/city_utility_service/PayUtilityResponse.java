package com.smartcity.city_utility_service;

import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "PayUtilityResponse", namespace = "http://smartcity.com/utility/schemas")
public class PayUtilityResponse {

    @XmlElement(namespace = "http://smartcity.com/utility/schemas")
    private String status;

    public void setStatus(String s) {
        this.status = s;
    }
}

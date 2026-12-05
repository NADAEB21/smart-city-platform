package com.smartcity.city_utility_service;

import jakarta.xml.bind.annotation.*;
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "citizenId"
})
@XmlRootElement(name = "GetUtilityRequest", namespace = "http://smartcity.com/utility/schemas")
public class GetUtilityRequest {
    @XmlElement(namespace = "http://smartcity.com/utility/schemas", required = true)
    protected String citizenId;

    public String getCitizenId() {
        return citizenId;
    }

    public void setCitizenId(String value) {
        this.citizenId = value;
    }
}

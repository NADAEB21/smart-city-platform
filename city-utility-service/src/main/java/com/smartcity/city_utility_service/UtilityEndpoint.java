package com.smartcity.city_utility_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class UtilityEndpoint {

    private static final String NAMESPACE_URI = "http://smartcity.com/utility/schemas";

    @Autowired
    private UtilityRepository repository;

    // Initialize DB with dummy data
    public UtilityEndpoint(UtilityRepository repository) {
        this.repository = repository;
        if (repository.count() == 0) {
            repository.save(new UtilityData("1", "450 kWh", "120 Liters")); // Citizen 1
            repository.save(new UtilityData("2", "200 kWh", "50 Liters")); // Citizen 2
        }
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetUtilityRequest")
    @ResponsePayload
    public GetUtilityResponse getUtility(@RequestPayload GetUtilityRequest request) {
        GetUtilityResponse response = new GetUtilityResponse();

        // Fetch from DB
        UtilityData data = repository.findById(request.getCitizenId()).orElse(null);

        if (data != null) {
            response.setEnergyUsage(data.getEnergyUsage());
            response.setWaterUsage(data.getWaterUsage());
        } else {
            response.setEnergyUsage("N/A");
            response.setWaterUsage("N/A");
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "PayUtilityRequest")
    @ResponsePayload
    public PayUtilityResponse payUtility(@RequestPayload PayUtilityRequest request) {
        PayUtilityResponse response = new PayUtilityResponse();

        UtilityData data = repository.findById(request.getCitizenId()).orElse(null);
        if (data != null) {
            data.setPaid(true);
            repository.save(data); // Update DB
            response.setStatus("PAYMENT SUCCESS: Thank you citizen " + request.getCitizenId());
        } else {
            response.setStatus("ERROR: User not found");
        }
        return response;
    }
}

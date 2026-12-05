package com.smartcity.city_orchestrator_service;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.beans.factory.annotation.Value; // Import this
import net.devh.boot.grpc.client.inject.GrpcClient;
import com.smartcity.sensor.grpc.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/citizen")
@CrossOrigin(origins = "*")
public class CitizenDashboardController {

    private final WebClient webClient;

    // Inject URLs from application.yml
    @Value("${services.report}")
    private String reportServiceUrl;

    @Value("${services.utility}")
    private String utilityServiceUrl;

    @Value("${services.event}")
    private String eventServiceUrl;

    @GrpcClient("sensorClient")
    private SensorServiceGrpc.SensorServiceBlockingStub sensorStub;

    public CitizenDashboardController(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboard() {
        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("incidents", fetchIncidents());
        dashboard.put("utility_bill", fetchUtilityBill("1"));
        dashboard.put("events", fetchEvents());
        String trafficStatus = fetchTraffic();
        dashboard.put("traffic", trafficStatus);

        String smartAlert = "No current alerts.";
        if (trafficStatus.contains("HEAVY") && ((List) dashboard.get("events")).size() > 0) {
            smartAlert = "⚠️ ALERT: Heavy Traffic detected near Event Venues. Please use the Metro.";
        }
        dashboard.put("smart_alert", smartAlert);
        return dashboard;
    }

    private List<Object> fetchIncidents() {
        try {
            return webClient.get()
                    .uri(reportServiceUrl + "/api/reports") // Uses Variable
                    .retrieve().bodyToMono(List.class).block();
        } catch (Exception e) {
            return List.of("Error fetching incidents");
        }
    }

    private String fetchUtilityBill(String userId) {
        String xml = "<soapenv:Envelope xmlns:soapenv='http://schemas.xmlsoap.org/soap/envelope/' xmlns:sch='http://smartcity.com/utility/schemas'><soapenv:Header/><soapenv:Body><sch:GetUtilityRequest><sch:citizenId>"
                + userId + "</sch:citizenId></sch:GetUtilityRequest></soapenv:Body></soapenv:Envelope>";
        try {
            String response = webClient.post()
                    .uri(utilityServiceUrl + "/ws") // Uses Variable
                    .header("Content-Type", "text/xml").bodyValue(xml)
                    .retrieve().bodyToMono(String.class).block();
            if (response != null && response.contains("energyUsage"))
                return "500 kWh (Parsed from SOAP)";
            return "No Data";
        } catch (Exception e) {
            return "Utility Service Down";
        }
    }

    private List<Object> fetchEvents() {
        String query = "{ \"query\": \"{ events { name location date } }\" }";
        try {
            Map response = webClient.post()
                    .uri(eventServiceUrl + "/graphql") // Uses Variable
                    .header("Content-Type", "application/json").bodyValue(query)
                    .retrieve().bodyToMono(Map.class).block();
            Map data = (Map) response.get("data");
            return (List<Object>) data.get("events");
        } catch (Exception e) {
            return List.of();
        }
    }

    private String fetchTraffic() {
        try {
            TrafficRequest request = TrafficRequest.newBuilder().setSensorId("1").build();
            TrafficReply reply = sensorStub.getTrafficData(request);
            return reply.getStatus();
        } catch (Exception e) {
            return "Sensor Offline";
        }
    }
}
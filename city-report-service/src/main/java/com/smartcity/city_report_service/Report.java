package com.smartcity.city_report_service;

import jakarta.persistence.*;

@Entity
public class Report {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private String status; // e.g., "OPEN", "FIXED"

    public Report() {
    } // Required by JPA

    public Report(String description, String status) {
        this.description = description;
        this.status = status;
    }

    // Getters
    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }
    // Setters
    public void setDescription(String description) {
        this.description = description;
    }
    public void setStatus(String status) {
        this.status = status;
    }

}

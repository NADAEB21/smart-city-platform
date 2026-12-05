package com.smartcity.city_event_service;

import jakarta.persistence.*;

@Entity
public class CityEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String date;
    private String location;

    public CityEvent() {
    }

    public CityEvent(String name, String date, String location) {
        this.name = name;
        this.date = date;
        this.location = location;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getLocation() {
        return location;
    }

}

package com.smartcity.city_event_service;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<CityEvent, Long> {
}

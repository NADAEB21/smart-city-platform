package com.smartcity.city_event_service;
//necessary imports
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import java.util.List;
import org.springframework.graphql.data.method.annotation.MutationMapping;
//@Controller annotation to indicate that this class serves as a controller
@Controller
public class EventController {

    private final EventRepository repository;

    public EventController(EventRepository repository) {
        this.repository = repository;
        if(repository.count() == 0) {
            repository.save(new CityEvent("Tech Summit 2025", "2025-10-10", "Convention Center"));
            repository.save(new CityEvent("Jazz Night", "2025-10-12", "City Park"));
        }
    }

    @QueryMapping
    public List<CityEvent> events() {
        return repository.findAll();
    }

    @QueryMapping
    public CityEvent eventById(@Argument String id) {
        return repository.findById(Long.parseLong(id)).orElse(null);
    }
    @MutationMapping
        public String bookEvent(@Argument String eventId, @Argument String citizenName) {
        // In a real app, we would save a "Booking" entity. 
        // For this demo, we just verify the event exists.
        return repository.findById(Long.parseLong(eventId))
            .map(event -> "Success! Ticket booked for " + citizenName + " at " + event.getName())
            .orElse("Error: Event not found.");
    }
}

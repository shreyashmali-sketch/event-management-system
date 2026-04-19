package com.campus.eventmanagement.controller;

import com.campus.eventmanagement.model.Category;
import com.campus.eventmanagement.model.Event;
import com.campus.eventmanagement.repository.CategoryRepository;
import com.campus.eventmanagement.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // Get all events
    @GetMapping
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    // Create event with category assignment
    @PostMapping
    public Event createEvent(@RequestBody Event event) {
        // Check if the request contains a category ID
        if (event.getCategory() != null && event.getCategory().getId() != null) {
            Optional<Category> category = categoryRepository.findById(event.getCategory().getId());
            category.ifPresent(event::setCategory);  // Assign category if exists
        }
        // Save event to database
        return eventRepository.save(event);
    }
}


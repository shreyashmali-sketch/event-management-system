package com.campus.eventmanagement.model;

import jakarta.persistence.*;

@Entity
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many Registrations belong to one User
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Many Registrations belong to one Event
    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    private String status; // e.g., "registered", "cancelled"

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

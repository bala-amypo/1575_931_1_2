package com.example.demo.entity;

import java.time.LocalDateTime;


public class Subscriber {
    private long id;
    private String name;
    private String email;
    private String preferredCategories;
    private LocalDateTime preferredLocations;
    public Subscriber() {
    }
    public Subscriber(String name, String email, String preferredCategories, LocalDateTime preferredLocations) {
        this.name = name;
        this.email = email;
        this.preferredCategories = preferredCategories;
        this.preferredLocations = preferredLocations;
    }
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPreferredCategories() {
        return preferredCategories;
    }
    public void setPreferredCategories(String preferredCategories) {
        this.preferredCategories = preferredCategories;
    }
    public LocalDateTime getPreferredLocations() {
        return preferredLocations;
    }
    public void setPreferredLocations(LocalDateTime preferredLocations) {
        this.preferredLocations = preferredLocations;
    }

    
}

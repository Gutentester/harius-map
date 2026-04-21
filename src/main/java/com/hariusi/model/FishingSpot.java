package com.hariusi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "fishing_spot")
public class FishingSpot {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private Double lat;
    private Double lng;
    private String riverName;
    private String bestFly;
    
    @Column(length = 500)
    private String notes;

    // Constructors
    public FishingSpot() {}
    
    public FishingSpot(String name, Double lat, Double lng, String riverName, String bestFly, String notes) {
        this.name = name;
        this.lat = lat;
        this.lng = lng;
        this.riverName = riverName;
        this.bestFly = bestFly;
        this.notes = notes;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getLat() { return lat; }
    public void setLat(Double lat) { this.lat = lat; }
    public Double getLng() { return lng; }
    public void setLng(Double lng) { this.lng = lng; }
    public String getRiverName() { return riverName; }
    public void setRiverName(String riverName) { this.riverName = riverName; }
    public String getBestFly() { return bestFly; }
    public void setBestFly(String bestFly) { this.bestFly = bestFly; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
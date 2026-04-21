package com.hariusi.model;

import jakarta.persistence.*;

import jakarta.persistence.*;

@Entity
@Table(name = "fly_pattern")
public class FlyPattern {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String localName;
    private String type;
    private String color;
    private Integer hookSizeMin;
    private Integer hookSizeMax;
    private String season;
    private String notes;

    public FlyPattern() {}

    // Геттеры и сеттеры (сгенерируй в IDEA)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getLocalName() { return localName; }
    public void setLocalName(String localName) { this.localName = localName; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public Integer getHookSizeMin() { return hookSizeMin; }
    public void setHookSizeMin(Integer hookSizeMin) { this.hookSizeMin = hookSizeMin; }
    public Integer getHookSizeMax() { return hookSizeMax; }
    public void setHookSizeMax(Integer hookSizeMax) { this.hookSizeMax = hookSizeMax; }
    public String getSeason() { return season; }
    public void setSeason(String season) { this.season = season; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    private String photoUrl;

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }
}
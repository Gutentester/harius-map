package com.hariusi.model;

import jakarta.persistence.*;

import jakarta.persistence.*;

@Entity
@Table(name = "river_section")
public class RiverSection {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String riverName;
    private String sectionName;
    private Double startLat;
    private Double startLng;
    private Double endLat;
    private Double endLng;
    private String description;
    private String depthInfo;
    private String bottomType;
    private String currentStrength;

    // constructors, getters, setters...
    public RiverSection() {}

    // Геттеры и сеттеры (сгенерируй в IDEA: Alt+Insert → Getter and Setter)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRiverName() { return riverName; }
    public void setRiverName(String riverName) { this.riverName = riverName; }
    public String getSectionName() { return sectionName; }
    public void setSectionName(String sectionName) { this.sectionName = sectionName; }
    public Double getStartLat() { return startLat; }
    public void setStartLat(Double startLat) { this.startLat = startLat; }
    public Double getStartLng() { return startLng; }
    public void setStartLng(Double startLng) { this.startLng = startLng; }
    public Double getEndLat() { return endLat; }
    public void setEndLat(Double endLat) { this.endLat = endLat; }
    public Double getEndLng() { return endLng; }
    public void setEndLng(Double endLng) { this.endLng = endLng; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getDepthInfo() { return depthInfo; }
    public void setDepthInfo(String depthInfo) { this.depthInfo = depthInfo; }
    public String getBottomType() { return bottomType; }
    public void setBottomType(String bottomType) { this.bottomType = bottomType; }
    public String getCurrentStrength() { return currentStrength; }
    public void setCurrentStrength(String currentStrength) { this.currentStrength = currentStrength; }


    @Column(columnDefinition = "TEXT")
    private String pathPoints;

    public String getPathPoints() {
        return pathPoints;
    }

    public void setPathPoints(String pathPoints) {
        this.pathPoints = pathPoints;
    }
}
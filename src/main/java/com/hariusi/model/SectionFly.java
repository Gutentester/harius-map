package com.hariusi.model;

import jakarta.persistence.*;

import jakarta.persistence.*;

@Entity
@Table(name = "section_fly")
public class SectionFly {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long sectionId;
    private Long flyId;
    private Integer effectiveness;
    private String bestTime;

    public SectionFly() {}

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getSectionId() { return sectionId; }
    public void setSectionId(Long sectionId) { this.sectionId = sectionId; }
    public Long getFlyId() { return flyId; }
    public void setFlyId(Long flyId) { this.flyId = flyId; }
    public Integer getEffectiveness() { return effectiveness; }
    public void setEffectiveness(Integer effectiveness) { this.effectiveness = effectiveness; }
    public String getBestTime() { return bestTime; }
    public void setBestTime(String bestTime) { this.bestTime = bestTime; }
}
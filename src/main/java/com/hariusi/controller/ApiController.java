package com.hariusi.controller;

import com.hariusi.model.RiverSection;
import com.hariusi.model.FlyPattern;
import com.hariusi.model.SectionFly;
import com.hariusi.repository.RiverSectionRepository;
import com.hariusi.repository.FlyPatternRepository;
import com.hariusi.repository.SectionFlyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private RiverSectionRepository riverSectionRepository;

    @Autowired
    private FlyPatternRepository flyPatternRepository;

    @Autowired
    private SectionFlyRepository sectionFlyRepository;

    @GetMapping("/sections")
    public List<RiverSection> getAllSections() {
        return riverSectionRepository.findAll();
    }

    @GetMapping("/section-flies")
    public Map<String, Object> getFliesForSection(@RequestParam Long sectionId) {
        Map<String, Object> result = new HashMap<>();

        List<SectionFly> sectionFlies = sectionFlyRepository.findBySectionId(sectionId);
        List<Long> flyIds = sectionFlies.stream().map(SectionFly::getFlyId).collect(Collectors.toList());
        List<FlyPattern> flies = flyPatternRepository.findAllById(flyIds);

        result.put("flies", flies);
        result.put("effectiveness", sectionFlies);

        return result;
    }

    @GetMapping("/section-path")
    public String getSectionPath(@RequestParam Long sectionId) {
        RiverSection section = riverSectionRepository.findById(sectionId).orElse(null);
        return section != null ? section.getPathPoints() : "[]";
    }
}
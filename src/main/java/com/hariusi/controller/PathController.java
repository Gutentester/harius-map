package com.hariusi.controller;

import com.hariusi.model.RiverSection;
import com.hariusi.repository.RiverSectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PathController {

    @Autowired
    private RiverSectionRepository riverSectionRepository;

    @PostMapping("/save-path")
    public String savePath(@RequestBody Map<String, String> payload) {
        Long sectionId = Long.parseLong(payload.get("sectionId"));
        String pathPoints = payload.get("pathPoints");

        RiverSection section = riverSectionRepository.findById(sectionId).orElse(null);
        if (section != null) {
            section.setPathPoints(pathPoints);
            riverSectionRepository.save(section);
            return "OK";
        }
        return "ERROR";
    }
}
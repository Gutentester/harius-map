package com.hariusi.controller;

import com.hariusi.model.RiverSection;
import com.hariusi.model.FlyPattern;
import com.hariusi.model.SectionFly;
import com.hariusi.repository.RiverSectionRepository;
import com.hariusi.repository.FlyPatternRepository;
import com.hariusi.repository.SectionFlyRepository;
import com.hariusi.service.WeatherService;
import com.hariusi.service.MoonService;
import com.hariusi.service.ForecastService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.*;
import java.util.stream.Collectors;

@Controller
public class SectionForecastController {

    @Autowired
    private RiverSectionRepository riverSectionRepository;

    @Autowired
    private FlyPatternRepository flyPatternRepository;

    @Autowired
    private SectionFlyRepository sectionFlyRepository;

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private MoonService moonService;

    @Autowired
    private ForecastService forecastService;

    @GetMapping("/forecast")
    public String getForecast(@RequestParam("sectionId") Long sectionId, Model model) {
        Optional<RiverSection> sectionOpt = riverSectionRepository.findById(sectionId);
        if (sectionOpt.isEmpty()) {
            return "redirect:/";
        }

        RiverSection section = sectionOpt.get();

        // Получаем погоду для середины участка
        double midLat = (section.getStartLat() + section.getEndLat()) / 2;
        double midLng = (section.getStartLng() + section.getEndLng()) / 2;
        var weather = weatherService.getCurrentWeather(midLat, midLng);
        var moon = moonService.getMoonPhase();
        var forecast = forecastService.calculateForecast(weather, moon);

        // Получаем мушки для участка
        List<SectionFly> sectionFlies = sectionFlyRepository.findBySectionId(sectionId);
        List<Long> flyIds = sectionFlies.stream().map(SectionFly::getFlyId).collect(Collectors.toList());
        List<FlyPattern> flies = flyPatternRepository.findAllById(flyIds);

        // Создаем карту эффективности
        Map<Long, Integer> effectivenessMap = new HashMap<>();
        for (SectionFly sf : sectionFlies) {
            effectivenessMap.put(sf.getFlyId(), sf.getEffectiveness());
        }

        model.addAttribute("section", section);
        model.addAttribute("flies", flies);
        model.addAttribute("effectivenessMap", effectivenessMap);
        model.addAttribute("forecastScore", forecast.score);
        model.addAttribute("recommendation", forecast.recommendation);

        return "forecast-section";
    }
}
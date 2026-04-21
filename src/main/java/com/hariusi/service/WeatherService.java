package com.hariusi.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public WeatherData getCurrentWeather(double lat, double lng) {
        try {
            String url = String.format(
                "https://api.open-meteo.com/v1/forecast?latitude=%f&longitude=%f&current_weather=true&hourly=precipitation",
                lat, lng
            );
            String response = restTemplate.getForObject(url, String.class);
            JsonNode root = objectMapper.readTree(response);
            JsonNode current = root.get("current_weather");
            
            double temp = current.get("temperature").asDouble();
            double windSpeed = current.get("windspeed").asDouble();
            
            // Давление в Open-Meteo нет в current_weather, используем среднее или отдельный запрос
            // Для MVP возьмем стандартное давление 750
            int pressure = 750;
            
            // Осадки: из hourly берем первый час
            JsonNode hourly = root.get("hourly");
            JsonNode precipitation = hourly.get("precipitation");
            double precip = 0;
            if (precipitation != null && precipitation.size() > 0) {
                precip = precipitation.get(0).asDouble();
            }
            boolean hasRain = precip > 0.1;
            
            return new WeatherData(temp, pressure, windSpeed, hasRain);
            
        } catch (Exception e) {
            e.printStackTrace();
            // Fallback данные при ошибке API
            return new WeatherData(15, 750, 8, false);
        }
    }
    
    public static class WeatherData {
        public final double temperature;
        public final int pressure;
        public final double windSpeed;
        public final boolean hasRain;
        
        public WeatherData(double temperature, int pressure, double windSpeed, boolean hasRain) {
            this.temperature = temperature;
            this.pressure = pressure;
            this.windSpeed = windSpeed;
            this.hasRain = hasRain;
        }
    }
}
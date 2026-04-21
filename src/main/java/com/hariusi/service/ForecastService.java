package com.hariusi.service;

import com.hariusi.service.WeatherService.WeatherData;
import com.hariusi.service.MoonService.MoonData;
import org.springframework.stereotype.Service;

@Service
public class ForecastService {

    public ForecastResult calculateForecast(WeatherData weather, MoonData moon) {
        int score = 5; // старт
        
        // Давление
        if (weather.pressure >= 750 && weather.pressure <= 760) score += 2;
        else if (weather.pressure < 740) score -= 2;
        
        // Температура
        if (weather.temperature >= 12 && weather.temperature <= 18) score += 2;
        else if (weather.temperature < 5 || weather.temperature > 25) score -= 2;
        
        // Ветер (km/h)
        if (weather.windSpeed < 10) score += 2;
        else if (weather.windSpeed > 20) score -= 2;
        
        // Осадки
        if (!weather.hasRain) score += 1;
        else score -= 2;
        
        // Луна
        if (moon.isWaxing || moon.isFullMoon) score += 1;
        
        // Ограничиваем от 0 до 10
        score = Math.max(0, Math.min(10, score));
        
        String recommendation;
        if (score >= 8) recommendation = "Отличный клёв! Бери сухую мушку №12-14";
        else if (score >= 5) recommendation = "Средний клёв. Попробуй нимфу тёмных тонов";
        else recommendation = "Клёв слабый. Используй мокрую мушку с блеском";
        
        return new ForecastResult(score, recommendation);
    }
    
    public static class ForecastResult {
        public final int score;
        public final String recommendation;
        
        public ForecastResult(int score, String recommendation) {
            this.score = score;
            this.recommendation = recommendation;
        }
    }
}
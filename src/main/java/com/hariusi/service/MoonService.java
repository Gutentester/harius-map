package com.hariusi.service;

import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class MoonService {

    public MoonData getMoonPhase() {
        int dayOfMonth = LocalDate.now().getDayOfMonth();
        
        // Простая заглушка: 1-14 день — растущая, 15-30 — убывающая
        boolean isWaxing = dayOfMonth <= 14;
        boolean isFullMoon = dayOfMonth == 15 || dayOfMonth == 16;
        
        return new MoonData(isWaxing, isFullMoon);
    }
    
    public static class MoonData {
        public final boolean isWaxing;
        public final boolean isFullMoon;
        
        public MoonData(boolean isWaxing, boolean isFullMoon) {
            this.isWaxing = isWaxing;
            this.isFullMoon = isFullMoon;
        }
        
        public String getPhaseDescription() {
            if (isFullMoon) return "Полнолуние";
            if (isWaxing) return "Растущая луна";
            return "Убывающая луна";
        }
    }
}
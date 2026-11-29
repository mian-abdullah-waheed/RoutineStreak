package com.example.routinestreak;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class StreakRules {
    public static int nextStreak(int current, String lastCompletion, LocalDate today) {
        if (lastCompletion == null || lastCompletion.isEmpty()) return 1;
        long days = ChronoUnit.DAYS.between(LocalDate.parse(lastCompletion), today);
        if (days == 1) return current + 1;
        if (days > 1) return 1;
        return current;
    }
}

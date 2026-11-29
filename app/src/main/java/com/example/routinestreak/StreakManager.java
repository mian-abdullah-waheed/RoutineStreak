package com.example.routinestreak;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class StreakManager {
    public static final String LAST_COMPLETION = "last_completion";
    public static final String FAILURE_DATE = "failure_date";

    public static boolean completedToday(PreferenceManager p, LocalDate today) {
        return today.toString().equals(p.get(LAST_COMPLETION, ""));
    }

    public static void complete(PreferenceManager p, LocalDate today) {
        if (completedToday(p, today)) return;
        String last = p.get(LAST_COMPLETION, "");
        String failure = p.get(FAILURE_DATE, "");
        int current = p.getInt("current_streak", 0);
        if (today.toString().equals(failure)) return;
        current = StreakRules.nextStreak(current, last, today);
        p.putInt("current_streak", current);
        p.putInt("best_streak", Math.max(current, p.getInt("best_streak", 0)));
        p.put(LAST_COMPLETION, today.toString());
    }

    public static void fail(PreferenceManager p, LocalDate today) {
        if (completedToday(p, today)) return;
        if (today.toString().equals(p.get(FAILURE_DATE, ""))) return;
        p.putInt("current_streak", 0);
        p.put(FAILURE_DATE, today.toString());
    }
}

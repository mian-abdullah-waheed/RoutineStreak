package com.example.routinestreak;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import java.time.LocalDate;
public class StreakRulesTest {
    @Test public void firstCompletionStartsAtOne() {
        assertEquals(1, StreakRules.nextStreak(0, "", LocalDate.of(2026,1,1)));
    }
    @Test public void consecutiveDateIncrements() {
        assertEquals(4, StreakRules.nextStreak(3, "2026-01-01", LocalDate.of(2026,1,2)));
    }
    @Test public void gapRestartsAtOne() {
        assertEquals(1, StreakRules.nextStreak(9, "2026-01-01", LocalDate.of(2026,1,3)));
    }
}

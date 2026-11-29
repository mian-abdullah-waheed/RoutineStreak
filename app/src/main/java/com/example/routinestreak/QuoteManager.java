package com.example.routinestreak;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class QuoteManager {
    private static final String[][] QUOTES = {
        {"Exercise", "Your body grows stronger each time you choose to show up.", "One steady session is better than a perfect plan left undone.", "Progress is built one honest repetition at a time."},
        {"Discipline", "Discipline is keeping a promise you made to yourself.", "A small action today is a vote for the person you want to become.", "You do not need a perfect day, just a deliberate next step."},
        {"Study", "Every focused minute makes tomorrow a little easier.", "A difficult chapter becomes manageable one page at a time.", "Consistency turns effort into understanding."},
        {"Reading", "A few pages each day can open a much bigger world.", "Keep reading. Quiet progress is still progress.", "One page is a beginning, not a small thing."},
        {"Personal Development", "Growth begins when you choose to try again.", "Your next decision matters more than yesterday's setback.", "Build the habit, and the results will have somewhere to grow."},
        {"General", "A setback is a moment, not your identity.", "Start again with what you learned, not with regret.", "You are allowed to reset and keep moving forward."}
    };

    public static String getQuote(String purpose, String previous) {
        String category = purpose == null ? "General" : purpose;
        if ("Daily Exercise".equalsIgnoreCase(category)) category = "Exercise";
        String[] selected = QUOTES[5];
        for (String[] group : QUOTES) if (group[0].equalsIgnoreCase(category)) selected = group;
        List<String> options = new ArrayList<>();
        for (int i = 1; i < selected.length; i++) if (!selected[i].equals(previous)) options.add(selected[i]);
        if (options.isEmpty()) for (int i = 1; i < selected.length; i++) options.add(selected[i]);
        return options.get(new Random().nextInt(options.size()));
    }
}

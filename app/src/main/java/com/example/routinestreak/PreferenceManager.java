package com.example.routinestreak;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenceManager {
    private final SharedPreferences prefs;
    public PreferenceManager(Context context) {
        prefs = context.getSharedPreferences("routine_streak_data", Context.MODE_PRIVATE);
    }
    public String get(String key, String fallback) { return prefs.getString(key, fallback); }
    public int getInt(String key, int fallback) { return prefs.getInt(key, fallback); }
    public long getLong(String key, long fallback) { return prefs.getLong(key, fallback); }
    public boolean getBoolean(String key, boolean fallback) { return prefs.getBoolean(key, fallback); }
    public void put(String key, String value) { prefs.edit().putString(key, value).apply(); }
    public void putInt(String key, int value) { prefs.edit().putInt(key, value).apply(); }
    public void putLong(String key, long value) { prefs.edit().putLong(key, value).apply(); }
    public void putBoolean(String key, boolean value) { prefs.edit().putBoolean(key, value).apply(); }
    public void clearProfile() {
        prefs.edit().remove("profile_name").remove("height").remove("weight")
            .remove("gender").remove("purpose").remove("routine").remove("profile_done").apply();
    }
}

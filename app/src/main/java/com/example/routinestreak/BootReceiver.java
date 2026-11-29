package com.example.routinestreak;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            PreferenceManager prefs = new PreferenceManager(context);
            if (prefs.getBoolean("reminder_enabled", false)) {
                ReminderScheduler.schedule(context, prefs.getInt("reminder_hour", 20), prefs.getInt("reminder_minute", 0));
            }
        }
    }
}

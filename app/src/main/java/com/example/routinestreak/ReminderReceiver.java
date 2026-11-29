package com.example.routinestreak;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public class ReminderReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context context, Intent intent) {
        String channelId = "routine_reminders";
        NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26) {
            manager.createNotificationChannel(new NotificationChannel(channelId, "Routine reminders", NotificationManager.IMPORTANCE_DEFAULT));
        }
        android.app.Notification.Builder builder = Build.VERSION.SDK_INT >= 26
            ? new android.app.Notification.Builder(context, channelId)
            : new android.app.Notification.Builder(context);
        builder.setSmallIcon(R.drawable.ic_streak)
            .setContentTitle("Time for your routine")
            .setContentText("A small step today keeps your streak moving.")
            .setAutoCancel(true);
        manager.notify(1001, builder.build());
    }
}

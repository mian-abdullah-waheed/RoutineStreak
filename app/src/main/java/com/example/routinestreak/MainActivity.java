package com.example.routinestreak;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.SystemClock;
import android.widget.*;
import java.time.LocalDate;
import java.util.Locale;

public class MainActivity extends Activity {
    private PreferenceManager prefs;
    private TextView greeting, routine, currentStreak, bestStreak, timerText, timerStatus, progress;
    private TextView exerciseTimerText, exerciseDurationText, reminderStatus;
    private Button startPause, resetTimer;
    private Handler handler = new Handler();
    private boolean timerRunning;
    private long timerBaseElapsed, timerStartedAt;
    private Runnable ticker;
    private CountDownTimer exerciseTimer;
    private long exerciseRemaining;
    private boolean exerciseRunning;
    private String[] exercises = {"Jumping Jacks", "Push Ups", "Squats", "Plank", "High Knees", "Lunges", "Stretching", "Walking"};
    private int[] durations = {30, 30, 30, 30, 30, 30, 60, 300};

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = new PreferenceManager(this);
        if (!prefs.getBoolean("profile_done", false)) {
            startActivity(new Intent(this, ProfileActivity.class)); finish(); return;
        }
        setContentView(R.layout.activity_main);
        bindViews();
        restoreTimer();
        updateDashboard();
        setupExercise();
        setupButtons();
        requestNotificationPermission();
        ticker = new Runnable() {
            @Override public void run() {
                if (timerRunning) {
                    long elapsed = timerBaseElapsed + (SystemClock.elapsedRealtime() - timerStartedAt);
                    timerText.setText(formatHMS(elapsed));
                    handler.postDelayed(this, 250);
                }
            }
        };
        if (timerRunning) handler.post(ticker);
    }

    private void bindViews() {
        greeting=findViewById(R.id.greetingText); routine=findViewById(R.id.routineNameText);
        currentStreak=findViewById(R.id.currentStreakText); bestStreak=findViewById(R.id.bestStreakText);
        timerText=findViewById(R.id.timerText); timerStatus=findViewById(R.id.timerStatusText);
        progress=findViewById(R.id.progressText); startPause=findViewById(R.id.startPauseButton);
        resetTimer=findViewById(R.id.resetTimerButton); exerciseTimerText=findViewById(R.id.exerciseTimerText);
        exerciseDurationText=findViewById(R.id.exerciseDurationText); reminderStatus=findViewById(R.id.reminderStatusText);
    }

    private void setupButtons() {
        startPause.setOnClickListener(v -> toggleRoutineTimer());
        resetTimer.setOnClickListener(v -> new AlertDialog.Builder(this).setTitle("Reset timer?")
            .setMessage("The elapsed time will be cleared.").setNegativeButton("Cancel", null)
            .setPositiveButton("Reset", (d,w) -> resetRoutineTimer()).show());
        findViewById(R.id.completeButton).setOnClickListener(v -> completeRoutine());
        findViewById(R.id.failButton).setOnClickListener(v -> failRoutine());
        findViewById(R.id.profileButton).setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
        findViewById(R.id.reminderButton).setOnClickListener(v -> chooseReminder());
        findViewById(R.id.exerciseStartButton).setOnClickListener(v -> startExercise());
        findViewById(R.id.exercisePauseButton).setOnClickListener(v -> pauseExercise());
        findViewById(R.id.exerciseResetButton).setOnClickListener(v -> resetExercise());
    }

    private void updateDashboard() {
        greeting.setText("Hello, " + prefs.get("profile_name", "there") + "!");
        routine.setText(prefs.get("routine", "Your routine"));
        currentStreak.setText(prefs.getInt("current_streak",0) + " days");
        bestStreak.setText(prefs.getInt("best_streak",0) + " days");
        boolean done = StreakManager.completedToday(prefs, LocalDate.now());
        progress.setText(done ? "Today's progress: completed ✓" : "Today's progress: not completed");
        reminderStatus.setText(prefs.getBoolean("reminder_enabled",false)
            ? String.format(Locale.getDefault(),"Reminder set for %02d:%02d",prefs.getInt("reminder_hour",20),prefs.getInt("reminder_minute",0))
            : "Reminder is off");
    }

    private void restoreTimer() {
        timerRunning = prefs.getBoolean("routine_timer_running", false);
        timerBaseElapsed = prefs.getLong("routine_timer_elapsed", 0);
        timerStartedAt = prefs.getLong("routine_timer_started_at", 0);
        if (timerRunning && timerStartedAt > 0) {
            timerBaseElapsed += SystemClock.elapsedRealtime() - timerStartedAt;
            timerStartedAt = SystemClock.elapsedRealtime();
            saveTimer();
        }
        timerText.setText(formatHMS(timerBaseElapsed));
        timerStatus.setText(timerRunning ? "Timer running" : (timerBaseElapsed > 0 ? "Paused" : "Ready when you are"));
        startPause.setText(timerRunning ? "Pause" : (timerBaseElapsed > 0 ? "Resume" : "Start"));
    }

    private void toggleRoutineTimer() {
        if (timerRunning) {
            timerBaseElapsed += SystemClock.elapsedRealtime() - timerStartedAt;
            timerRunning = false;
            handler.removeCallbacks(ticker);
        } else {
            timerRunning = true;
            timerStartedAt = SystemClock.elapsedRealtime();
            handler.removeCallbacks(ticker);
            handler.post(ticker);
        }
        saveTimer();
        timerStatus.setText(timerRunning ? "Timer running" : "Paused");
        startPause.setText(timerRunning ? "Pause" : "Resume");
        timerText.setText(formatHMS(timerBaseElapsed + (timerRunning ? SystemClock.elapsedRealtime()-timerStartedAt : 0)));
    }

    private void saveTimer() {
        prefs.putBoolean("routine_timer_running",timerRunning);
        prefs.putLong("routine_timer_elapsed",timerBaseElapsed);
        prefs.putLong("routine_timer_started_at",timerStartedAt);
    }

    private void resetRoutineTimer() {
        timerRunning=false; timerBaseElapsed=0; timerStartedAt=0; handler.removeCallbacks(ticker);
        saveTimer(); timerText.setText("00:00:00"); timerStatus.setText("Ready when you are"); startPause.setText("Start");
    }

    private void completeRoutine() {
        LocalDate today=LocalDate.now();
        if (StreakManager.completedToday(prefs,today)) {
            Toast.makeText(this,"Today's routine is already completed.",Toast.LENGTH_LONG).show(); return;
        }
        if (today.toString().equals(prefs.get(StreakManager.FAILURE_DATE,""))) {
            new AlertDialog.Builder(this).setTitle("Today's failure is recorded")
                .setMessage("You already marked today as a failure. Completion cannot be added for the same day.")
                .setPositiveButton("OK",null).show(); return;
        }
        new AlertDialog.Builder(this).setTitle("Complete routine?")
            .setMessage("Mark today's routine as completed?")
            .setNegativeButton("Not yet",null)
            .setPositiveButton("Complete",(d,w)->{
                StreakManager.complete(prefs,today);
                updateDashboard();
                Toast.makeText(this,"Routine completed. Well done!",Toast.LENGTH_LONG).show();
            }).show();
    }

    private void failRoutine() {
        LocalDate today=LocalDate.now();
        if (StreakManager.completedToday(prefs, today)) {
            Toast.makeText(this,"Today's routine is already completed. Failure cannot also be recorded.",Toast.LENGTH_LONG).show(); return;
        }
        if (today.toString().equals(prefs.get(StreakManager.FAILURE_DATE,""))) {
            Toast.makeText(this,"Today's failure has already been recorded.",Toast.LENGTH_LONG).show(); return;
        }
        new AlertDialog.Builder(this).setTitle("Report a missed routine?")
            .setMessage("Your current streak will reset to zero. Your best streak and history will stay safe.")
            .setNegativeButton("Cancel",null)
            .setPositiveButton("Yes, report",(d,w)->{
                StreakManager.fail(prefs,today);
                resetRoutineTimer();
                String quote=QuoteManager.getQuote(prefs.get("purpose","General"),prefs.get("last_quote",""));
                prefs.put("last_quote",quote);
                updateDashboard();
                new AlertDialog.Builder(this).setTitle("One day does not define you")
                    .setMessage("“"+quote+"”").setPositiveButton("Keep going",null).show();
            }).show();
    }

    private void setupExercise() {
        Spinner spinner=findViewById(R.id.exerciseSpinner);
        ArrayAdapter<String> adapter=new ArrayAdapter<>(this,android.R.layout.simple_spinner_item,exercises);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            public void onItemSelected(android.widget.AdapterView<?> p, android.view.View v, int position, long id) {
                resetExercise();
                exerciseRemaining=durations[position]*1000L;
                exerciseDurationText.setText("Suggested timer: "+durations[position]+" seconds");
                updateExerciseText();
            }
            public void onNothingSelected(android.widget.AdapterView<?> p) {}
        });
        exerciseRemaining=durations[0]*1000L;
        updateExerciseText();
    }

    private void startExercise() {
        if (exerciseRunning) return;
        if (exerciseRemaining<=0) exerciseRemaining=durations[((Spinner)findViewById(R.id.exerciseSpinner)).getSelectedItemPosition()]*1000L;
        exerciseRunning=true;
        exerciseTimer=new CountDownTimer(exerciseRemaining,100) {
            public void onTick(long millis) { exerciseRemaining=millis; updateExerciseText(); }
            public void onFinish() {
                exerciseRemaining=0; exerciseRunning=false; updateExerciseText();
                new AlertDialog.Builder(MainActivity.this).setTitle("Exercise complete!")
                    .setMessage("Nice work. Take a moment to recover.").setPositiveButton("Done",null).show();
            }
        }.start();
    }
    private void pauseExercise() {
        if (exerciseTimer!=null) exerciseTimer.cancel();
        exerciseRunning=false;
        updateExerciseText();
    }
    private void resetExercise() {
        if (exerciseTimer!=null) exerciseTimer.cancel();
        exerciseRunning=false;
        Spinner spinner=findViewById(R.id.exerciseSpinner);
        int index=spinner.getSelectedItemPosition();
        exerciseRemaining=durations[Math.max(0,index)]*1000L;
        updateExerciseText();
    }
    private void updateExerciseText() {
        long seconds=Math.max(0,exerciseRemaining/1000);
        exerciseTimerText.setText(String.format(Locale.getDefault(),"%02d:%02d",seconds/60,seconds%60));
    }

    private void chooseReminder() {
        if (prefs.getBoolean("reminder_enabled", false)) {
            new AlertDialog.Builder(this).setTitle("Daily reminder")
                .setItems(new String[]{"Change reminder time", "Turn reminder off"}, (dialog, which) -> {
                    if (which == 0) showReminderTimePicker();
                    else {
                        ReminderScheduler.cancel(this);
                        prefs.putBoolean("reminder_enabled", false);
                        updateDashboard();
                        Toast.makeText(this, "Reminder turned off", Toast.LENGTH_SHORT).show();
                    }
                }).show();
        } else {
            showReminderTimePicker();
        }
    }

    private void showReminderTimePicker() {
        java.util.Calendar now=java.util.Calendar.getInstance();
        new TimePickerDialog(this,(view,hour,minute)->{
            if (Build.VERSION.SDK_INT>=33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},77);
            }
            prefs.putBoolean("reminder_enabled",true); prefs.putInt("reminder_hour",hour); prefs.putInt("reminder_minute",minute);
            ReminderScheduler.schedule(this,hour,minute);
            updateDashboard();
            Toast.makeText(this,"Daily reminder saved",Toast.LENGTH_SHORT).show();
        },now.get(java.util.Calendar.HOUR_OF_DAY),now.get(java.util.Calendar.MINUTE),true).show();
    }

    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT>=33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},77);
    }

    private String formatHMS(long millis) {
        long seconds=millis/1000;
        return String.format(Locale.getDefault(),"%02d:%02d:%02d",seconds/3600,(seconds%3600)/60,seconds%60);
    }

    @Override protected void onResume() {
        super.onResume();
        if (prefs!=null && prefs.getBoolean("profile_done",false) && greeting!=null) updateDashboard();
    }
    @Override protected void onPause() {
        super.onPause();
        if (timerRunning) {
            timerBaseElapsed += SystemClock.elapsedRealtime()-timerStartedAt;
            timerStartedAt=SystemClock.elapsedRealtime();
            saveTimer();
        }
    }
    @Override protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(ticker);
        if (exerciseTimer!=null) exerciseTimer.cancel();
    }
}

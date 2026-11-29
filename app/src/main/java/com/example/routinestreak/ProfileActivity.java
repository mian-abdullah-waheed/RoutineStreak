package com.example.routinestreak;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.content.Intent;

public class ProfileActivity extends Activity {
    private PreferenceManager prefs;
    private EditText name, height, weight, routine;
    private Spinner gender, purpose;
    private boolean editingExistingProfile;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        setContentView(R.layout.activity_profile);
        prefs = new PreferenceManager(this);
        editingExistingProfile = prefs.getBoolean("profile_done", false);
        name = findViewById(R.id.nameInput);
        height = findViewById(R.id.heightInput);
        weight = findViewById(R.id.weightInput);
        routine = findViewById(R.id.routineInput);
        gender = findViewById(R.id.genderSpinner);
        purpose = findViewById(R.id.purposeSpinner);
        setSpinner(gender, new String[]{"Prefer not to say", "Female", "Male", "Other"});
        setSpinner(purpose, new String[]{"Daily Exercise", "Discipline", "Study", "Reading", "Personal Development", "Custom Routine"});
        if (prefs.getBoolean("profile_done", false)) {
            name.setText(prefs.get("profile_name", ""));
            height.setText(prefs.get("height", ""));
            weight.setText(prefs.get("weight", ""));
            routine.setText(prefs.get("routine", ""));
            select(gender, prefs.get("gender", "Prefer not to say"));
            select(purpose, prefs.get("purpose", "Daily Exercise"));
        }
        Button save = findViewById(R.id.saveProfileButton);
        save.setOnClickListener(v -> saveProfile());
    }

    private void setSpinner(Spinner spinner, String[] values) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, values);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }
    private void select(Spinner spinner, String value) {
        for (int i=0;i<spinner.getCount();i++) if (spinner.getItemAtPosition(i).toString().equals(value)) spinner.setSelection(i);
    }
    private void saveProfile() {
        String fullName = name.getText().toString().trim();
        String routineName = routine.getText().toString().trim();
        if (fullName.isEmpty()) { name.setError("Please enter your name"); return; }
        if (routineName.isEmpty()) routineName = purpose.getSelectedItem().toString();
        prefs.put("profile_name", fullName);
        prefs.put("height", height.getText().toString().trim());
        prefs.put("weight", weight.getText().toString().trim());
        prefs.put("gender", gender.getSelectedItem().toString());
        prefs.put("purpose", purpose.getSelectedItem().toString());
        prefs.put("routine", routineName);
        prefs.putBoolean("profile_done", true);
        Toast.makeText(this, "Profile saved", Toast.LENGTH_SHORT).show();
        if (!editingExistingProfile) startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}

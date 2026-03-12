package com.example.hmhospital;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvWelcomeName;
    private Button btnLogout;
    private MaterialCardView cardBook, cardDoctor, cardMyApps;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Lock to Portrait
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setContentView(R.layout.activity_dashboard);

        // 1. Link to XML
        tvWelcomeName = findViewById(R.id.tv_welcome_name);
        btnLogout = findViewById(R.id.btn_logout);
        cardBook = findViewById(R.id.card_book_appointment);
        cardDoctor = findViewById(R.id.card_find_doctor);
        cardMyApps = findViewById(R.id.card_my_appointments);

        // 2. Read from the Vault
        SharedPreferences prefs = getSharedPreferences("HMS_Vault", MODE_PRIVATE);
        String patientName = prefs.getString("patientName", "Patient"); // "Patient" is the fallback if name is missing

        // Update the UI with their actual name!
        tvWelcomeName.setText(patientName + "!");

        // 3. Logout Logic
        btnLogout.setOnClickListener(v -> {
            // Open the vault editor and clear EVERYTHING
            SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();

            // Send them back to Login
            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            startActivity(intent);
            finish(); // Close the dashboard
        });

        // 4. Navigation Clicks
        cardDoctor.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, DoctorListActivity.class);
            startActivity(intent);
        });

        cardBook.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, BookingActivity.class);
            startActivity(intent);
        });

        cardMyApps.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, AppointmentHistoryActivity.class);
            startActivity(intent);
        });
    }
}
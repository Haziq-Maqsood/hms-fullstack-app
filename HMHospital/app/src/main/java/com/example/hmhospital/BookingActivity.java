package com.example.hmhospital;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class BookingActivity extends AppCompatActivity {

    private AutoCompleteTextView spinnerDoctor;
    private Button btnPickDate, btnConfirmBooking;
    private TextView tvSelectedDate;
    private TextInputEditText etReason;

    private List<Doctor> doctorList;
    private Long selectedDoctorId = -1L;
    private String formattedDateTime = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Lock to Portrait
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setContentView(R.layout.activity_booking);

        // 1. Link to XML
        spinnerDoctor = findViewById(R.id.spinner_doctor);
        btnPickDate = findViewById(R.id.btn_pick_date);
        btnConfirmBooking = findViewById(R.id.btn_confirm_booking);
        tvSelectedDate = findViewById(R.id.tv_selected_date);
        etReason = findViewById(R.id.et_reason);

        // 2. Load Doctors into the Dropdown
        fetchDoctorsForDropdown();

        // 3. Setup the Calendar & Clock Popups
        btnPickDate.setOnClickListener(v -> openDateTimePicker());

        // 4. Handle the Booking Submit
        btnConfirmBooking.setOnClickListener(v -> submitAppointment());
    }

    private void fetchDoctorsForDropdown() {
        // 1. Find and SHOW the loader
        android.widget.ProgressBar loader = findViewById(R.id.progress_loader);
        loader.setVisibility(android.view.View.VISIBLE);

        RetrofitClient.getApi().getAllDoctors().enqueue(new Callback<List<Doctor>>() {
            @Override
            public void onResponse(Call<List<Doctor>> call, Response<List<Doctor>> response) {
                loader.setVisibility(android.view.View.GONE); // 2. HIDE it

                if (response.isSuccessful() && response.body() != null) {
                    doctorList = response.body();
                    String[] doctorNames = new String[doctorList.size()];
                    for (int i = 0; i < doctorList.size(); i++) {
                        doctorNames[i] = "Dr. " + doctorList.get(i).getLastName() + " (" + doctorList.get(i).getSpecialization() + ")";
                    }
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(BookingActivity.this, android.R.layout.simple_dropdown_item_1line, doctorNames);
                    spinnerDoctor.setAdapter(adapter);
                    spinnerDoctor.setOnItemClickListener((parent, view, position, id) -> {
                        selectedDoctorId = doctorList.get(position).getId();
                    });
                } else {
                    Toast.makeText(BookingActivity.this, "Failed to load doctors.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Doctor>> call, Throwable t) {
                loader.setVisibility(android.view.View.GONE); // 3. HIDE it
                Toast.makeText(BookingActivity.this, "Network error loading doctors.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openDateTimePicker() {
        final Calendar c = Calendar.getInstance();

        // First, open the Date Picker
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
            c.set(Calendar.YEAR, year);
            c.set(Calendar.MONTH, month);
            c.set(Calendar.DAY_OF_MONTH, dayOfMonth);

            // Once they pick a Date, immediately open the Time Picker!
            TimePickerDialog timePickerDialog = new TimePickerDialog(this, (timeView, hourOfDay, minute) -> {
                c.set(Calendar.HOUR_OF_DAY, hourOfDay);
                c.set(Calendar.MINUTE, minute);

                // Format the exact way Spring Boot wants it: YYYY-MM-DDTHH:MM:00
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:00", Locale.getDefault());
                formattedDateTime = sdf.format(c.getTime());

                // Show a friendly version to the user
                SimpleDateFormat displayFormat = new SimpleDateFormat("MMM dd, yyyy - hh:mm a", Locale.getDefault());
                tvSelectedDate.setText(displayFormat.format(c.getTime()));

            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), false);
            timePickerDialog.show();

        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));

        // Prevent booking in the past!
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
        datePickerDialog.show();
    }

    private void submitAppointment() {
        String reason = etReason.getText().toString().trim();

        // Strict Validation!
        if (selectedDoctorId == -1L) {
            Toast.makeText(this, "Please select a doctor!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (formattedDateTime.isEmpty()) {
            Toast.makeText(this, "Please select a date and time!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (reason.isEmpty()) {
            etReason.setError("Please briefly describe your symptoms");
            etReason.requestFocus();
            return;
        }

        // GRAB THE PATIENT ID FROM THE VAULT!
        SharedPreferences prefs = getSharedPreferences("HMS_Vault", MODE_PRIVATE);
        Long patientId = prefs.getLong("patientId", -1L);

        if (patientId == -1L) {
            Toast.makeText(this, "Session error. Please logout and login again.", Toast.LENGTH_LONG).show();
            return;
        }

        // Build the Package
        AppointmentRequest request = new AppointmentRequest(patientId, selectedDoctorId, formattedDateTime, reason);

        // Send the Delivery Truck
        RetrofitClient.getApi().bookAppointment(request).enqueue(new Callback<Void>() { // Using Void because Spring Boot doesn't return anything here
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(BookingActivity.this, "Appointment Confirmed!", Toast.LENGTH_LONG).show();
                    finish(); // Go back to the dashboard!
                } else {
                    Toast.makeText(BookingActivity.this, "Server rejected the booking.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                Toast.makeText(BookingActivity.this, "Network error. Check Spring Boot.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
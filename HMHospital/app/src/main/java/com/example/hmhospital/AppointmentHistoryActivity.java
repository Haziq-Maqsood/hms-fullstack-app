package com.example.hmhospital;

import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AppointmentHistoryActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AppointmentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setContentView(R.layout.activity_appointment_history);

        recyclerView = findViewById(R.id.recycler_appointments);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fetchMyHistory();
    }

    private void fetchMyHistory() {
        // 1. Find the loader and SHOW it
        android.widget.ProgressBar loader = findViewById(R.id.progress_loader);
        loader.setVisibility(android.view.View.VISIBLE);

        SharedPreferences prefs = getSharedPreferences("HMS_Vault", MODE_PRIVATE);
        Long myPatientId = prefs.getLong("patientId", -1L);

        RetrofitClient.getApi().getAllAppointments().enqueue(new Callback<List<Appointment>>() {
            @Override
            public void onResponse(Call<List<Appointment>> call, Response<List<Appointment>> response) {
                loader.setVisibility(android.view.View.GONE); // 2. HIDE it

                if (response.isSuccessful() && response.body() != null) {
                    List<Appointment> allAppointments = response.body();
                    List<Appointment> myAppointments = new java.util.ArrayList<>();

                    for (Appointment appt : allAppointments) {
                        if (appt.getPatient() != null && appt.getPatient().getId() == myPatientId) {
                            myAppointments.add(appt);
                        }
                    }

                    adapter = new AppointmentAdapter(myAppointments);
                    recyclerView.setAdapter(adapter);
                } else {
                    Toast.makeText(AppointmentHistoryActivity.this, "Failed to load history", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Appointment>> call, Throwable t) {
                loader.setVisibility(android.view.View.GONE); // 3. HIDE it
                Toast.makeText(AppointmentHistoryActivity.this, "Network Error.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
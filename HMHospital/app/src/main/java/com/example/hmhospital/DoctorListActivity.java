package com.example.hmhospital;

import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DoctorListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DoctorAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Lock to Portrait
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setContentView(R.layout.activity_doctor_list);

        // 1. Setup the RecyclerView
        recyclerView = findViewById(R.id.recycler_doctors);
        recyclerView.setLayoutManager(new LinearLayoutManager(this)); // Tells it to scroll vertically!

        // 2. Fetch the data from your backend
        fetchDoctorsFromDatabase();
    }

    private void fetchDoctorsFromDatabase() {
        // 1. Find the loader and SHOW it
        android.widget.ProgressBar loader = findViewById(R.id.progress_loader);
        loader.setVisibility(android.view.View.VISIBLE);

        RetrofitClient.getApi().getAllDoctors().enqueue(new Callback<List<Doctor>>() {
            @Override
            public void onResponse(Call<List<Doctor>> call, Response<List<Doctor>> response) {
                loader.setVisibility(android.view.View.GONE); // 2. HIDE it when data arrives

                if (response.isSuccessful() && response.body() != null) {
                    List<Doctor> doctors = response.body();
                    adapter = new DoctorAdapter(doctors);
                    recyclerView.setAdapter(adapter);
                } else {
                    Toast.makeText(DoctorListActivity.this, "Failed to load doctors", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Doctor>> call, Throwable t) {
                loader.setVisibility(android.view.View.GONE); // 3. HIDE it on error too
                Toast.makeText(DoctorListActivity.this, "Network Error", Toast.LENGTH_LONG).show();
            }
        });
    }
}
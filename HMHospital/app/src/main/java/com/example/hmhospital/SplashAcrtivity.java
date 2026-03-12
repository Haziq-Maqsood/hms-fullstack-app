package com.example.hmhospital;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SplashAcrtivity extends AppCompatActivity {

    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_acrtivity);
        tvStatus = findViewById(R.id.tv_status);

        checkServer();
    }

    private void checkServer() {
        RetrofitClient.getApi().checkConnection().enqueue(new Callback<List<Object>>() {
            @Override
            public void onResponse(Call<List<Object>> call, Response<List<Object>> response) {
                // If we get ANY response, the server is UP!
                proceedToApp();
            }

            @Override
            public void onFailure(Call<List<Object>> call, Throwable t) {
                // If it fails, the server is OFF
                tvStatus.setText("Server is Offline. Please start Spring Boot.");
            }
        });
    }

    private void proceedToApp() {
        SharedPreferences prefs = getSharedPreferences("HMS_Vault", MODE_PRIVATE);
        boolean isLoggedIn = prefs.getBoolean("isLoggedIn", false);

        Intent intent;
        if (isLoggedIn) {
            intent = new Intent(SplashAcrtivity.this, DashboardActivity.class);
        } else {
            intent = new Intent(SplashAcrtivity.this, MainActivity.class);
        }
        startActivity(intent);
        finish();
    }
}
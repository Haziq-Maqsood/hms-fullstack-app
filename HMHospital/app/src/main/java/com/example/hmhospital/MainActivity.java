package com.example.hmhospital;

import android.content.Intent;

import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import retrofit2.Call;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etCnic, etPassword;
    private Button btnLogin;
    private TextView tvRegisterLink;
    private android.app.ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. THE AUTO-LOGIN CHECK
        // Open the vault the exact second the app launches

        // Lock to Portrait
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setContentView(R.layout.activity_main);

        // Link the Java variables to the XML IDs
        etCnic = findViewById(R.id.et_login_cnic);
        etPassword = findViewById(R.id.et_login_password);
        btnLogin = findViewById(R.id.btn_login);
        tvRegisterLink = findViewById(R.id.tv_register_link);
        progressDialog = new android.app.ProgressDialog(this);
        progressDialog.setMessage("Authenticating... Please wait");
        progressDialog.setCancelable(false); // Prevents user from clicking away

        // Login Button Click
        btnLogin.setOnClickListener(v -> {
            String cnic = etCnic.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            etCnic.setError(null);
            etPassword.setError(null);

            if (cnic.isEmpty() || password.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter all fields!", Toast.LENGTH_SHORT).show();
                return;
            }
            if (cnic.length() != 13) {
                etCnic.setError("CNIC must be exactly 13 digits");
                etCnic.requestFocus();
                return;
            }
            if (password.length() < 4) {
                etPassword.setError("Password must be at least 4 characters");
                etPassword.requestFocus();
                return;
            }

            LoginRequest request = new LoginRequest(cnic, password);

            RetrofitClient.getApi().loginPatient(request).enqueue(new retrofit2.Callback<Patient>() {
                @Override
                public void onResponse(Call<Patient> call, retrofit2.Response<Patient> response) {
                    if (response.isSuccessful() && response.body() != null) {

                        Patient loggedInPatient = response.body();

                        // 2. SAVE TO THE VAULT
                        SharedPreferences.Editor editor = getSharedPreferences("HMS_Vault", MODE_PRIVATE).edit();
                        editor.putBoolean("isLoggedIn", true);
                        editor.putLong("patientId", loggedInPatient.getId()); // Save ID for booking appointments
                        editor.putString("patientName", loggedInPatient.getFirstName());
                        editor.apply(); // Locks the vault

                        Toast.makeText(MainActivity.this, "Welcome back, " + loggedInPatient.getFirstName() + "!", Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(MainActivity.this, "Invalid CNIC or Password!", Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Call<Patient> call, Throwable t) {
                    Toast.makeText(MainActivity.this, "Network Error. Check Server Connection.", Toast.LENGTH_LONG).show();
                }
            });
            progressDialog.show();

            RetrofitClient.getApi().loginPatient(request).enqueue(new retrofit2.Callback<Patient>() {
                @Override
                public void onResponse(Call<Patient> call, retrofit2.Response<Patient> response) {
                    progressDialog.dismiss(); // HIDE LOADER
                    if (response.isSuccessful()) {
                        // ... move to dashboard ...
                    } else {
                        Toast.makeText(MainActivity.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onFailure(Call<Patient> call, Throwable t) {
                    progressDialog.dismiss(); // HIDE LOADER
                    Toast.makeText(MainActivity.this, "Server Timeout", Toast.LENGTH_SHORT).show();
                }
            });
        });

        tvRegisterLink.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }
}
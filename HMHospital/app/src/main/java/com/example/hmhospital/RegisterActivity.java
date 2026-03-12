package com.example.hmhospital;

import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;

import retrofit2.Call;

public class RegisterActivity extends AppCompatActivity {

    // 1. Declare Variables
    private TextInputEditText etFname, etLname, etCnic, etPhone, etAddress, etPassword;
    private AutoCompleteTextView etBlood; // This is the dropdown!
    private Button btnRegister;
    private TextView tvBackToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Lock to Portrait
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        setContentView(R.layout.activity_register);

        // 2. Link Variables to XML
        etFname = findViewById(R.id.et_reg_fname);
        etLname = findViewById(R.id.et_reg_lname);
        etCnic = findViewById(R.id.et_reg_cnic);
        etPhone = findViewById(R.id.et_reg_phone);
        etAddress = findViewById(R.id.et_reg_address);
        etPassword = findViewById(R.id.et_reg_password);
        etBlood = findViewById(R.id.et_reg_blood);
        btnRegister = findViewById(R.id.btn_register);
        tvBackToLogin = findViewById(R.id.tv_back_to_login);

        // 3. Populate the Blood Group Dropdown
        String[] bloodGroups = new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-", "Unknown"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line, // Built-in Android layout for dropdown lists
                bloodGroups
        );
        etBlood.setAdapter(adapter);

        // 4. Handle "Back to Login" Click
        tvBackToLogin.setOnClickListener(v -> {
            finish(); // This elegantly closes the Register screen and drops them back to the Login screen
        });

        // 5. Handle "Sign Up" Click
        // 5. Handle "Sign Up" Click with Strict Validation
        btnRegister.setOnClickListener(v -> {
            // Step 1: Grab all the text
            String fname = etFname.getText().toString().trim();
            String lname = etLname.getText().toString().trim();
            String cnic = etCnic.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String blood = etBlood.getText().toString().trim();
            String address = etAddress.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Step 2: Clear any old errors
            etFname.setError(null);
            etLname.setError(null);
            etCnic.setError(null);
            etPhone.setError(null);
            etBlood.setError(null);
            etAddress.setError(null);
            etPassword.setError(null);

            // Step 3: Check for empty fields from top to bottom
            if (fname.isEmpty()) { etFname.setError("First name is required"); etFname.requestFocus(); return; }
            if (lname.isEmpty()) { etLname.setError("Last name is required"); etLname.requestFocus(); return; }

            if (cnic.isEmpty()) { etCnic.setError("CNIC is required"); etCnic.requestFocus(); return; }
            if (cnic.length() != 13) { etCnic.setError("CNIC must be exactly 13 digits"); etCnic.requestFocus(); return; }

            if (phone.isEmpty()) { etPhone.setError("Phone number is required"); etPhone.requestFocus(); return; }

            if (blood.isEmpty()) { etBlood.setError("Please select a blood group"); etBlood.requestFocus(); return; }

            if (address.isEmpty()) { etAddress.setError("Address is required"); etAddress.requestFocus(); return; }

            if (password.isEmpty()) { etPassword.setError("Password is required"); etPassword.requestFocus(); return; }
            if (password.length() < 4) { etPassword.setError("Password must be at least 4 characters"); etPassword.requestFocus(); return; }

            // Step 4: If the code survives all those checks, the data is perfect!
//            Toast.makeText(RegisterActivity.this, "Data is perfect! Connecting to Server...", Toast.LENGTH_SHORT).show();

            // TODO: We will write the Retrofit API call here to save the patient to MySQL!
            // Step 4: If the code survives all those checks, build the Package!
            Patient newPatient = new Patient(fname, lname, cnic, phone, password, blood, address);

            // Step 5: Send the Delivery Truck!
            RetrofitClient.getApi().registerPatient(newPatient).enqueue(new retrofit2.Callback<Patient>() {
                @Override
                public void onResponse(Call<Patient> call, retrofit2.Response<Patient> response) {
                    if (response.isSuccessful()) {
                        Toast.makeText(RegisterActivity.this, "Registration Successful!", Toast.LENGTH_LONG).show();
                        finish(); // Send them back to the Login screen!
                    } else {
                        Toast.makeText(RegisterActivity.this, "Error: CNIC or Phone might already exist.", Toast.LENGTH_LONG).show();
                    }
                }

                @Override
                public void onFailure(Call<Patient> call, Throwable t) {
                    Toast.makeText(RegisterActivity.this, "Network Error: Is Spring Boot running?", Toast.LENGTH_LONG).show();
                }
            });
        });
    }
}
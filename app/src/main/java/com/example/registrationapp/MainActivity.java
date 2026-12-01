package com.example.registrationapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText etName, etEmail, etPassword, etAge, etMobile;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etAge = findViewById(R.id.etAge);
        etMobile = findViewById(R.id.etMobile);
        btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String email = etEmail.getText().toString().trim();
                String pass = etPassword.getText().toString().trim();
                String age = etAge.getText().toString().trim();
                String mobile = etMobile.getText().toString().trim();

                // --- VALIDATION ---
                if(name.isEmpty()){
                    etName.setError("Enter Name");
                    return;
                }
                if(email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                    etEmail.setError("Enter Valid Email");
                    return;
                }
                if(pass.isEmpty() || pass.length() < 6){
                    etPassword.setError("Password must be 6+ characters");
                    return;
                }
                if(age.isEmpty() || Integer.parseInt(age) <= 0){
                    etAge.setError("Enter Valid Age");
                    return;
                }
                if(mobile.isEmpty() || mobile.length() != 10){
                    etMobile.setError("Enter 10 digit Mobile No");
                    return;
                }

                //
                Toast.makeText(MainActivity.this, "Registration Successful", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
package com.example.baustevents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ManagementActivity extends AppCompatActivity {

    EditText edtName, edtDept, edtPass;
    Button btnLogin;
    TextView tvMakeEvent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_management);

        edtName = findViewById(R.id.edtName);
        edtDept = findViewById(R.id.edtDept);
        edtPass = findViewById(R.id.edtPass);
        btnLogin = findViewById(R.id.btnLogin);
        tvMakeEvent = findViewById(R.id.tvMakeEvent);

        // 🔹 Login button click
        btnLogin.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String dept = edtDept.getText().toString().trim();
            String pass = edtPass.getText().toString().trim();

            if (name.isEmpty() || dept.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else if (pass.equals("1234")) { // Simple test password
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

                // 🔹 TEMPORARY: If EventActivity not created yet
                Toast.makeText(this, "EventActivity not created yet!", Toast.LENGTH_SHORT).show();

                // ✅ FUTURE: Uncomment this after creating EventActivity
                // startActivity(new Intent(ManagementActivity.this, EventActivity.class));
            } else {
                Toast.makeText(this, "Incorrect password", Toast.LENGTH_SHORT).show();
            }
        });

        // 🔹 "Make a New Event" link click
        tvMakeEvent.setOnClickListener(v -> {
            // TEMPORARY: just show Toast until EventActivity exists
            Toast.makeText(this, "Go to Make Event page (EventActivity not created yet)", Toast.LENGTH_SHORT).show();

            // ✅ FUTURE: Uncomment after creating EventActivity
            // startActivity(new Intent(ManagementActivity.this, EventActivity.class));
        });
    }
}

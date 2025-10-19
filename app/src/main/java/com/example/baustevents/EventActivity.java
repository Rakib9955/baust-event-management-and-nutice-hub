package com.example.baustevents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class EventActivity extends AppCompatActivity {

    EditText edtName, edtID, edtPass;
    Button btnLogin;
    TextView tvSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_event);

        // Edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        edtName = findViewById(R.id.edtName);
        edtID = findViewById(R.id.edtID);
        edtPass = findViewById(R.id.edtPass);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignUp = findViewById(R.id.tvSignUp);

        // Login button click
        btnLogin.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String id = edtID.getText().toString().trim();
            String pass = edtPass.getText().toString().trim();

            if(name.isEmpty() || id.isEmpty() || pass.isEmpty()){
                Toast.makeText(EventActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else if(pass.equals("1234")){ // simple test password
                Toast.makeText(EventActivity.this, "Login Successful!", Toast.LENGTH_SHORT).show();

                // TODO: Go to next page for events
                // startActivity(new Intent(EventActivity.this, NextPageActivity.class));
            } else {
                Toast.makeText(EventActivity.this, "Incorrect Password", Toast.LENGTH_SHORT).show();
            }
        });

        // Sign Up link click
        tvSignUp.setOnClickListener(v -> {
            Intent intent = new Intent(EventActivity.this, UserSignUpActivity.class);
            startActivity(intent);
        });
    }
}

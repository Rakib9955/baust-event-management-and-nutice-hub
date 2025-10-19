package com.example.baustevents;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class UserLoginActivity extends AppCompatActivity {

    EditText edtName, edtID, edtPass;
    Button btnLogin;
    TextView tvSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_login);

        edtName = findViewById(R.id.edtName);
        edtID = findViewById(R.id.edtID);
        edtPass = findViewById(R.id.edtPass);
        btnLogin = findViewById(R.id.btnLogin);
        tvSignUp = findViewById(R.id.tvSignUp);

        // 🔹 Login button click
        btnLogin.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String id = edtID.getText().toString().trim();
            String pass = edtPass.getText().toString().trim();

            if (name.isEmpty() || id.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else if (pass.equals("1234")) { // simple test password
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(UserLoginActivity.this, EventActivity.class));
            } else {
                Toast.makeText(this, "Incorrect password", Toast.LENGTH_SHORT).show();
            }
        });

        // 🔹 Sign Up link click
        tvSignUp.setOnClickListener(v -> {
            startActivity(new Intent(UserLoginActivity.this, UserSignUpActivity.class));
        });
    }
}

package com.example.baustevents;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UserSignUpActivity extends AppCompatActivity {

    EditText edtName, edtID, edtPassword, edtDept, edtBatch, edtEmail;
    Button btnSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_sign_up);

        // Edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        edtName = findViewById(R.id.edtName);
        edtID = findViewById(R.id.edtID);
        edtPassword = findViewById(R.id.edtPassword);
        edtDept = findViewById(R.id.edtDept);
        edtBatch = findViewById(R.id.edtBatch);
        edtEmail = findViewById(R.id.edtEmail);
        btnSignUp = findViewById(R.id.btnSignUp);

        // Sign Up button click
        btnSignUp.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String id = edtID.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();
            String dept = edtDept.getText().toString().trim();
            String batch = edtBatch.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();

            if(name.isEmpty() || id.isEmpty() || password.isEmpty() || dept.isEmpty() || batch.isEmpty() || email.isEmpty()){
                Toast.makeText(UserSignUpActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(UserSignUpActivity.this, "Sign Up Successful!", Toast.LENGTH_SHORT).show();

                // TODO: save user info to database or SharedPreferences
                edtName.setText("");
                edtID.setText("");
                edtPassword.setText("");
                edtDept.setText("");
                edtBatch.setText("");
                edtEmail.setText("");
            }
        });
    }
}

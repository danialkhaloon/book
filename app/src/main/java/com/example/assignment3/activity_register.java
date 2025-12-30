package com.example.assignment3;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class activity_register extends AppCompatActivity {
    EditText etEmail, etPassword;
    Button btnSignup;
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnSignup = findViewById(R.id.btnSignup);

        auth = FirebaseAuth.getInstance();

        btnSignup.setOnClickListener(v -> {
            auth.createUserWithEmailAndPassword(
                    etEmail.getText().toString(),
                    etPassword.getText().toString()
            ).addOnCompleteListener(task -> {
                if(task.isSuccessful()){
                    Toast.makeText(this,"Account Created",Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        });
    }
}
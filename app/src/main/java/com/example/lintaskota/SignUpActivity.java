package com.example.lintaskota;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Objects;

public class SignUpActivity extends AppCompatActivity {

    private TextInputEditText etName, etEmail, etPassword;
    private MaterialButton btnSignUp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnSignUp = findViewById(R.id.btnSignUp);

        btnSignUp.setOnClickListener(v -> registerUser());
        findViewById(R.id.tvLogin).setOnClickListener(v -> finish());
    }

    private void registerUser() {
        String name = Objects.requireNonNull(etName.getText()).toString().trim();
        String email = Objects.requireNonNull(etEmail.getText()).toString().trim();
        String password = Objects.requireNonNull(etPassword.getText()).toString().trim();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Harap isi semua bidang!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Save to SharedPreferences (MOCK DATABASE)
        SharedPreferences prefs = getSharedPreferences("UserDB", MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(email, password); // Key is email, value is password
        editor.putString(email + "_name", name);
        editor.apply();

        Toast.makeText(this, getString(R.string.signup_success), Toast.LENGTH_LONG).show();
        finish(); // Go back to Login
    }
}

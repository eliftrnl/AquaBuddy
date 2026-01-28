package com.bilgi.aquabuddy;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private EditText etEmail, etPassword;
    private Button btnLogin, btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // activity_main.xml modern tasarımını yükler
        setContentView(R.layout.activity_main);

        mAuth = FirebaseAuth.getInstance();

        // UI Elemanlarını yeni ID'lere göre bağlıyoruz
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);

        // Pencere insets ayarları (Tam ekran uyumluluğu için)
        View mainView = findViewById(android.R.id.content);
        if (mainView != null) {
            ViewCompat.setOnApplyWindowInsetsListener(mainView, (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        // --- SIGN UP (Register) Button Action ---
        btnRegister.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (!email.isEmpty() && !password.isEmpty()) {
                Toast.makeText(MainActivity.this, "Creating account...", Toast.LENGTH_SHORT).show();

                mAuth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener(this, task -> {
                            if (task.isSuccessful()) {
                                hideKeyboard(v);
                                Toast.makeText(MainActivity.this, "Registration Successful! ✅", Toast.LENGTH_SHORT).show();
                                navigateToNext();
                            } else {
                                String error = task.getException() != null ? task.getException().getMessage() : "Unknown error";
                                Toast.makeText(MainActivity.this, "Error: " + error, Toast.LENGTH_LONG).show();
                            }
                        });
            } else {
                Toast.makeText(MainActivity.this, "Please enter email and password!", Toast.LENGTH_SHORT).show();
            }
        });

        // --- LOGIN Button Action ---
        btnLogin.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (!email.isEmpty() && !password.isEmpty()) {
                Toast.makeText(MainActivity.this, "Logging in...", Toast.LENGTH_SHORT).show();

                mAuth.signInWithEmailAndPassword(email, password)
                        .addOnCompleteListener(this, task -> {
                            if (task.isSuccessful()) {
                                hideKeyboard(v);
                                navigateToNext();
                            } else {
                                Toast.makeText(MainActivity.this, "Login Failed! Please check your credentials.", Toast.LENGTH_SHORT).show();
                            }
                        });
            } else {
                Toast.makeText(MainActivity.this, "Please fill in all fields!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Ortak geçiş metodu
    private void navigateToNext() {
        Intent intent = new Intent(MainActivity.this, InfoActivity.class);
        startActivity(intent);
        finish();
    }

    // Profesyonel dokunuş: Klavyeyi kapatır
    private void hideKeyboard(View view) {
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}
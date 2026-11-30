package com.example.coinvision;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.coinvision.data.UserDao;
import com.example.coinvision.databinding.ActivityLoginBinding;
import com.example.coinvision.model.UserEntity;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint //
public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;

    @Inject // 👉 ហៅ UserDao មកប្រើដើម្បីឆែកមើល User ក្នុង Database
    UserDao userDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ១. ឆែកមើលថាតើធ្លាប់ Login ហើយឬនៅ? (Auto Login)
        SharedPreferences prefs = getSharedPreferences("UserSession", MODE_PRIVATE);
        boolean isLoggedIn = prefs.getBoolean("isLoggedIn", false);

        if (isLoggedIn) {
            // បើធ្លាប់ Login ហើយ ឱ្យចូល Dashboard តែម្តង កុំឱ្យវាយម្តងទៀត
            startActivity(new Intent(this, DashboardActivity.class));
            finish();
            return;
        }

        // ២. Event ពេលចុចប៊ូតុង Login
        binding.btnLogin.setOnClickListener(v -> loginUser());

        // ៣. Event ពេលចុច "Sign Up" (បង្កើតថ្មី)
        // ត្រូវប្រាកដថាប្អូនមាន TextView ឈ្មោះ tvRegister ក្នុង XML (មើលខាងក្រោម)
        binding.tvRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void loginUser() {
        String email = binding.etEmail.getText().toString().trim();
        String password = binding.etPassword.getText().toString().trim();

        // Validation
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(LoginActivity.this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Show Loading
        binding.progressBar.setVisibility(View.VISIBLE);
        binding.btnLogin.setVisibility(View.INVISIBLE);

        // Delay 2 វិនាទី ដើម្បីមើលទៅដូចកំពុង Load
        new Handler(Looper.getMainLooper()).postDelayed(() -> {

            // 👉 ៤. ហៅ Database មកឆែកមើល User
            UserEntity user = userDao.login(email, password);

            if (user != null) {
                // --- ជោគជ័យ (រកឃើញ User) ---

                // Save ទុកក្នុង SharedPreferences (ដើម្បីឱ្យ Settings ស្គាល់)
                getSharedPreferences("UserSession", MODE_PRIVATE)
                        .edit()
                        .putString("email", user.email)
                        .putString("name", user.name) // យកឈ្មោះពិតពី Database
                        .putBoolean("isLoggedIn", true)
                        .apply();

                Toast.makeText(LoginActivity.this, "Welcome back, " + user.name + "!", Toast.LENGTH_SHORT).show();

                // បើកទៅ Dashboard
                Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
                startActivity(intent);
                finish();

            } else {
                // --- បរាជ័យ (រកមិនឃើញ) ---
                binding.progressBar.setVisibility(View.GONE);
                binding.btnLogin.setVisibility(View.VISIBLE);
                Toast.makeText(LoginActivity.this, "Invalid Email or Password!", Toast.LENGTH_SHORT).show();
            }

        }, 2000);
    }
}
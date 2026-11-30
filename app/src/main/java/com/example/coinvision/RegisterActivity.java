package com.example.coinvision;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.coinvision.data.UserDao;
import com.example.coinvision.databinding.ActivityRegisterBinding;
import com.example.coinvision.model.UserEntity;

import javax.inject.Inject;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;

    @Inject
    UserDao userDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ១. Event ចុចប៊ូតុងចុះឈ្មោះ
        binding.btnRegister.setOnClickListener(v -> {
            String name = binding.etName.getText().toString().trim();
            String email = binding.etEmail.getText().toString().trim();
            String password = binding.etPassword.getText().toString().trim();

            // Validation
            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // ឆែកមើលថាអ៊ីមែលជាន់គ្នាអត់ (Check Duplicate)
            UserEntity existingUser = userDao.checkEmail(email);

            if (existingUser != null) {
                // បើមាន Email នេះហើយ
                Toast.makeText(this, "Email already exists!", Toast.LENGTH_SHORT).show();
            } else {
                // Save ចូល Database
                UserEntity newUser = new UserEntity(name, email, password);
                userDao.registerUser(newUser);

                Toast.makeText(this, "Registered Successfully!", Toast.LENGTH_SHORT).show();
                finish(); // បិទផ្ទាំងនេះ ដើម្បីត្រឡប់ទៅ Login វិញ
            }
        });

        // ២. Event ចុចអក្សរ "Login" ដើម្បីត្រឡប់ក្រោយ
        binding.tvLogin.setOnClickListener(v -> {
            finish();
        });
    }
}
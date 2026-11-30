package com.example.coinvision;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.coinvision.data.UserDao;
import com.example.coinvision.databinding.ActivitySecurityBinding; // បង្កើត Layout សិនចាំ Import
import com.example.coinvision.model.UserEntity;
import javax.inject.Inject;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SecurityActivity extends AppCompatActivity {

    private ActivitySecurityBinding binding;
    @Inject UserDao userDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySecurityBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ប៊ូតុង Back
        binding.btnBack.setOnClickListener(v -> finish());

        // ប៊ូតុង Update
        binding.btnUpdate.setOnClickListener(v -> changePassword());
    }

    private void changePassword() {
        String oldPass = binding.etOldPass.getText().toString().trim();
        String newPass = binding.etNewPass.getText().toString().trim();
        String confirmPass = binding.etConfirmPass.getText().toString().trim();

        // 1. Validation
        if (oldPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!newPass.equals(confirmPass)) {
            Toast.makeText(this, "New passwords do not match!", Toast.LENGTH_SHORT).show();
            return;
        }

        // 2. យក Email បច្ចុប្បន្ន
        String email = getSharedPreferences("UserSession", MODE_PRIVATE).getString("email", "");

        // 3. ឆែក Password ចាស់ក្នុង Database
        UserEntity user = userDao.login(email, oldPass); // ប្រើ method login ដើម្បីឆែក

        if (user != null) {
            // ត្រូវហើយ -> Update ដាក់ថ្មី
            userDao.updatePassword(email, newPass);
            Toast.makeText(this, "Password Updated Successfully!", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            // ខុស Password ចាស់
            Toast.makeText(this, "Incorrect Current Password!", Toast.LENGTH_SHORT).show();
        }
    }
}
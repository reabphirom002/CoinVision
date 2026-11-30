package com.example.coinvision;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.example.coinvision.data.UserDao;
import com.example.coinvision.databinding.FragmentSettingsBinding;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SettingsFragment extends Fragment {

    private FragmentSettingsBinding binding;
    private ActivityResultLauncher<Intent> imagePickerLauncher;
    private SharedPreferences prefs;
    private String currentUserEmail;
    private String PREF_IMAGE_KEY;

    @Inject
    UserDao userDao; // ហៅ Database មកប្រើសម្រាប់ Delete Account

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ១. Init SharedPreferences & Data
        prefs = getActivity().getSharedPreferences("UserSession", Context.MODE_PRIVATE);
        String savedName = prefs.getString("name", "User");
        currentUserEmail = prefs.getString("email", "No Email");
        PREF_IMAGE_KEY = "profile_image_" + currentUserEmail;

        // ២. បង្ហាញទិន្នន័យលើអេក្រង់
        binding.tvProfileName.setText(savedName);
        binding.tvProfileEmail.setText(currentUserEmail);

        // ៣. Load រូបភាព Profile
        loadProfileImage();

        // ៤. Setup Image Picker (សម្រាប់ទទួលរូបពី Gallery)
        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Uri selectedImageUri = result.getData().getData();
                        if (selectedImageUri != null) {
                            try {
                                // យក Permission ដើម្បីកុំឱ្យបាត់រូបពេល Restart ទូរស័ព្ទ
                                requireActivity().getContentResolver().takePersistableUriPermission(
                                        selectedImageUri,
                                        Intent.FLAG_GRANT_READ_URI_PERMISSION
                                );
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            // Save និងបង្ហាញរូប
                            saveImageToPrefs(selectedImageUri.toString());
                        }
                    }
                }
        );

        // ៥. Event ចុចលើរូប ឬ កាមេរ៉ា -> បើក Gallery
        binding.cardProfile.setOnClickListener(v -> openGallery());
        binding.ivEditPhoto.setOnClickListener(v -> openGallery());

        // ៦. Event ចុចលុបរូប (Icon ធុងសម្រាម)
        binding.ivDeletePhoto.setOnClickListener(v -> {
            new AlertDialog.Builder(getContext())
                    .setTitle("Remove Photo")
                    .setMessage("Are you sure you want to remove your profile picture?")
                    .setPositiveButton("Remove", (dialog, which) -> deleteProfileImage())
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        // ៧. Event ចុចចូល Security (ប្ដូរលេខសម្ងាត់)
        binding.btnSecurity.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), SecurityActivity.class));
        });

        // ៨. Event ចុចចូល About App
        binding.btnAbout.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), AboutActivity.class));
        });

        // ៩. Event Logout
        binding.btnLogout.setOnClickListener(v -> performLogout());

        // ១០. Event Delete Account (លុបគណនីចោល)
        binding.btnDeleteAccount.setOnClickListener(v -> {
            new AlertDialog.Builder(getContext())
                    .setTitle("Delete Account ⚠️")
                    .setMessage("Are you sure? This will delete your account permanently!")
                    .setPositiveButton("DELETE", (dialog, which) -> deleteAccountPermanently())
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    // --- Helper Methods ---

    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("image/*");
        imagePickerLauncher.launch(intent);
    }

    private void saveImageToPrefs(String uriString) {
        prefs.edit().putString(PREF_IMAGE_KEY, uriString).apply();
        loadProfileImage();
        Toast.makeText(getContext(), "Profile Updated!", Toast.LENGTH_SHORT).show();
    }

    private void deleteProfileImage() {
        // លុបពី Storage
        prefs.edit().remove(PREF_IMAGE_KEY).commit(); // ប្រើ commit ឱ្យដាច់

        // លាងសម្អាត Cache ក្នុង View
        Glide.with(this).clear(binding.ivProfile);
        binding.ivProfile.setImageDrawable(null);

        // ដាក់រូប Default
        binding.ivProfile.setImageResource(android.R.drawable.sym_def_app_icon);
        binding.ivDeletePhoto.setVisibility(View.GONE);

        Toast.makeText(getContext(), "Photo Removed", Toast.LENGTH_SHORT).show();
    }

    private void loadProfileImage() {
        String imageUriString = prefs.getString(PREF_IMAGE_KEY, null);

        if (imageUriString != null) {
            // មានរូប -> បង្ហាញ (Skip Cache ដើម្បីឱ្យច្បាស់ថាបង្ហាញរូបថ្មី)
            Glide.with(this)
                    .load(Uri.parse(imageUriString))
                    .diskCacheStrategy(DiskCacheStrategy.NONE)
                    .skipMemoryCache(true)
                    .into(binding.ivProfile);
            binding.ivDeletePhoto.setVisibility(View.VISIBLE);
        } else {
            // អត់រូប -> លាងសម្អាត និងដាក់ Default
            Glide.with(this).clear(binding.ivProfile);
            binding.ivProfile.setImageResource(android.R.drawable.sym_def_app_icon);
            binding.ivDeletePhoto.setVisibility(View.GONE);
        }
    }

    private void deleteAccountPermanently() {
        // 1. លុប User ចេញពី Database
        userDao.deleteUserByEmail(currentUserEmail);

        // 2. លុបរូប Profile ចេញពី Prefs
        deleteProfileImage();

        // 3. Logout ចេញ
        performLogout();

        Toast.makeText(getContext(), "Account Deleted Successfully!", Toast.LENGTH_SHORT).show();
    }

    private void performLogout() {
        // លុប Session (ទុកតែរូបភាពក្នុង Prefs បើគ្រាន់តែ Logout ធម្មតា)
        // បើ Delete Account គឺយើងបានហៅ deleteProfileImage() ពីខាងលើរួចហើយ
        SharedPreferences.Editor editor = prefs.edit();
        editor.remove("isLoggedIn");
        editor.remove("name");
        editor.remove("email");
        editor.apply();

        Intent intent = new Intent(getActivity(), LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }
}
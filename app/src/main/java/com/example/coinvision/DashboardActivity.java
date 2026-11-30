package com.example.coinvision;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.coinvision.databinding.ActivityDashboardBinding;
import com.google.android.material.navigation.NavigationBarView;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class DashboardActivity extends AppCompatActivity {

    private ActivityDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ១. បង្ហាញ MarketFragment ដំបូងគេពេលបើក App មកភ្លាម
        loadFragment(new MarketFragment());

        // ២. ចាប់ Event ពេលចុច Menu ខាងក្រោម
        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            Fragment selectedFragment = null;

            // ពិនិត្យមើលថាគេចុចលើប៊ូតុងមួយណា
            int itemId = item.getItemId();

            if (itemId == R.id.nav_market) {
                selectedFragment = new MarketFragment();
            } else if (itemId == R.id.nav_portfolio) {
                selectedFragment = new PortfolioFragment();
            } else if (itemId == R.id.nav_settings) {
                selectedFragment = new SettingsFragment();
            }

            // ហៅ function ប្ដូរ Fragment
            if (selectedFragment != null) {
                loadFragment(selectedFragment);
            }
            return true;
        });
    }

    // Function សម្រាប់ប្ដូរ Fragment
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
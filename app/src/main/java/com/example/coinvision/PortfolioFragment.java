package com.example.coinvision;

import android.app.AlertDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.coinvision.data.PortfolioDao;
import com.example.coinvision.databinding.FragmentPortfolioBinding;
import com.example.coinvision.model.PortfolioEntity;
import com.example.coinvision.ui.PortfolioAdapter;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class PortfolioFragment extends Fragment {

    private FragmentPortfolioBinding binding;
    private PortfolioAdapter adapter;

    private SharedPreferences walletPrefs;  // សម្រាប់ទុកលុយ
    private SharedPreferences sessionPrefs; // សម្រាប់មើលថាអ្នកណា Login

    private String currentUserEmail; // អ៊ីមែលអ្នកកំពុងប្រើ
    private String USER_CASH_KEY;   // Key សម្រាប់សម្គាល់លុយរបស់ម្នាក់ៗ

    @Inject
    PortfolioDao portfolioDao;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentPortfolioBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // ១. ទាញយក Email របស់អ្នកដែលកំពុង Login
        sessionPrefs = getActivity().getSharedPreferences("UserSession", Context.MODE_PRIVATE);
        currentUserEmail = sessionPrefs.getString("email", "unknown_user");

        // ២. បង្កើត Key សម្រាប់លុយ ដោយផ្អែកលើ Email (ឧ. cash_visal@gmail.com)
        // ធ្វើបែបនេះ លុយអ្នកណា របស់ក្នឹង អត់លាយគ្នាទេ
        USER_CASH_KEY = "cash_balance_" + currentUserEmail;

        // ៣. Init Wallet Prefs
        walletPrefs = getActivity().getSharedPreferences("UserWallet", Context.MODE_PRIVATE);

        // Setup RecyclerView
        adapter = new PortfolioAdapter();
        adapter.setOnItemLongClickListener(this::showDeleteDialog);

        binding.rvPortfolio.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvPortfolio.setAdapter(adapter);

        // Event Buttons
        binding.btnDeposit.setOnClickListener(v -> showTransactionDialog(true));
        binding.btnWithdraw.setOnClickListener(v -> showTransactionDialog(false));
    }

    @Override
    public void onResume() {
        super.onResume();
        loadPortfolioData();
    }

    private void loadPortfolioData() {
        // ១. ទាញកាក់ពី Database (Room)
        // (ចំណាំ៖ បើចង់ឱ្យល្អ PortfolioDao គួរតែ Filter តាម User ID ដែរ តែសម្រាប់ពេលនេះយើងទុកសិន)
        List<PortfolioEntity> myCoins = portfolioDao.getAllCoins();
        adapter.setCoins(myCoins);

        // ២. គណនាតម្លៃកាក់ (Crypto)
        double cryptoValue = 0;
        for (PortfolioEntity coin : myCoins) {
            cryptoValue += coin.price;
        }

        // ៣. ទាញសាច់ប្រាក់ USD (Cash) តាមរយៈ Key របស់ User នោះ
        double cashBalance = walletPrefs.getFloat(USER_CASH_KEY, 0.0f);

        // ៤. បូកចូលគ្នា
        double totalBalance = cryptoValue + cashBalance;

        // ៥. បង្ហាញ
        binding.tvBalance.setText(String.format("$ %,.2f", totalBalance));
        binding.tvLabel.setText("Total Balance (Cash: $" + String.format("%,.0f", cashBalance) + ")");
    }

    private void showTransactionDialog(boolean isDeposit) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(isDeposit ? "Deposit USD" : "Withdraw USD");

        final EditText input = new EditText(getContext());
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        input.setHint("Enter amount");
        builder.setView(input);

        builder.setPositiveButton("Confirm", (dialog, which) -> {
            String amountStr = input.getText().toString().trim();
            if (!amountStr.isEmpty()) {
                double amount = Double.parseDouble(amountStr);
                processTransaction(amount, isDeposit);
            }
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    private void processTransaction(double amount, boolean isDeposit) {
        // ១. យកលុយចាស់របស់ User នោះមក
        double currentCash = walletPrefs.getFloat(USER_CASH_KEY, 0.0f);

        if (isDeposit) {
            currentCash += amount;
            Toast.makeText(getContext(), "Deposited: $" + amount, Toast.LENGTH_SHORT).show();
        } else {
            if (currentCash >= amount) {
                currentCash -= amount;
                Toast.makeText(getContext(), "Withdrawn: $" + amount, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Insufficient balance!", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // ២. Save លុយថ្មីទៅកាន់ Key របស់ User នោះវិញ
        // (ប្រើ commit() ដើម្បី Save ភ្លាមៗ)
        walletPrefs.edit().putFloat(USER_CASH_KEY, (float) currentCash).apply();

        // ៣. Refresh UI
        loadPortfolioData();
    }

    private void showDeleteDialog(PortfolioEntity coin) {
        new AlertDialog.Builder(getContext())
                .setTitle("Delete Asset")
                .setMessage("Remove " + coin.name + " from portfolio?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    portfolioDao.deleteCoin(coin);
                    loadPortfolioData();
                    Toast.makeText(getContext(), "Removed!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("No", null)
                .show();
    }
}
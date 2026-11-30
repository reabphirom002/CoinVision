package com.example.coinvision;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.coinvision.data.CryptoApi;
import com.example.coinvision.databinding.FragmentMarketBinding;
import com.example.coinvision.model.CoinModel;
import com.example.coinvision.ui.CoinAdapter;

import java.util.List;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

@AndroidEntryPoint
public class MarketFragment extends Fragment {

    private FragmentMarketBinding binding;
    private CoinAdapter adapter;

    @Inject
    CryptoApi cryptoApi;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMarketBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Setup RecyclerView
        adapter = new CoinAdapter();

        // 👉 ដាក់ Event Click ត្រង់នេះ
        adapter.setOnItemClickListener(coin -> {
            // បង្កើត Intent ទៅកាន់ DetailActivity
            Intent intent = new Intent(getContext(), DetailActivity.class);

            // ផ្ញើទិន្នន័យទៅជាមួយ (ដើម្បីបង្ហាញនៅខាងនោះ)
            intent.putExtra("name", coin.getName());
            intent.putExtra("symbol", coin.getSymbol());
            intent.putExtra("price", coin.getCurrentPrice());
            intent.putExtra("image", coin.getImage());

            startActivity(intent);
        });

        binding.rvCoins.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.rvCoins.setAdapter(adapter);

        // ហៅ API
        loadCoinData();
    }

    private void loadCoinData() {
        // បង្ហាញ ProgressBar របស់ System តិចតួច (បើមាន)
        // cryptoApi.getCoins("usd", "market_cap_desc", 20, 1, false)...

        cryptoApi.getCoins("usd", "market_cap_desc", 20, 1, false).enqueue(new Callback<List<CoinModel>>() {
            @Override
            public void onResponse(Call<List<CoinModel>> call, Response<List<CoinModel>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.setCoins(response.body());
                } else {
                    Toast.makeText(getContext(), "Error: " + response.message(), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<CoinModel>> call, Throwable t) {
                Toast.makeText(getContext(), "Fail: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                Log.e("API_ERROR", t.getMessage());
            }
        });
    }
}
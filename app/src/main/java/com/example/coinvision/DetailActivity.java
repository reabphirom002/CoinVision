package com.example.coinvision;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.coinvision.data.PortfolioDao;
import com.example.coinvision.databinding.ActivityDetailBinding;
import com.example.coinvision.model.PortfolioEntity;

import javax.inject.Inject;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint // 👉 សំខាន់ណាស់! បើអត់ដាក់គឺអត់ស្គាល់ Database ទេ
public class DetailActivity extends AppCompatActivity {

    private ActivityDetailBinding binding;

    @Inject // 👉 ហៅអ្នកបញ្ជា Database មកប្រើ
    PortfolioDao portfolioDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // ១. ទទួលទិន្នន័យពី Intent (ដែលផ្ញើមកពី MarketFragment)
        String name = getIntent().getStringExtra("name");
        String symbol = getIntent().getStringExtra("symbol");
        String image = getIntent().getStringExtra("image");
        double price = getIntent().getDoubleExtra("price", 0.0);

        // ២. បង្ហាញទិន្នន័យលើអេក្រង់
        binding.tvDetailName.setText(name);
        binding.tvDetailSymbol.setText(symbol != null ? symbol.toUpperCase() : "");
        binding.tvDetailPrice.setText(String.format("$ %,.2f", price)); // ដាក់ក្បៀសឱ្យស្អាត

        // Load រូបភាព
        Glide.with(this).load(image).into(binding.ivDetailIcon);

        // ៣. ប៊ូតុង Back
        binding.btnBack.setOnClickListener(v -> finish());

        // ៤. ប៊ូតុង ADD TO PORTFOLIO (Save ចូល Database)
        binding.btnBuy.setOnClickListener(v -> {

            // បង្កើតទិន្នន័យថ្មីមួយ
            PortfolioEntity myCoin = new PortfolioEntity(name, symbol, price, image);

            // បញ្ជាឱ្យ DAO Save ចូល Table
            portfolioDao.insertCoin(myCoin);

            // បង្ហាញសារជោគជ័យ
            Toast.makeText(this, "Successfully added " + name + "!", Toast.LENGTH_SHORT).show();

            // បិទផ្ទាំង Detail នេះចោល ដើម្បីត្រឡប់ទៅ Market វិញ
            finish();
        });
    }
}
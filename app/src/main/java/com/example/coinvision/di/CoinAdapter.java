package com.example.coinvision.ui;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.coinvision.databinding.ItemCoinBinding;
import com.example.coinvision.model.CoinModel;

import java.util.ArrayList;
import java.util.List;

public class CoinAdapter extends RecyclerView.Adapter<CoinAdapter.CoinViewHolder> {

    private List<CoinModel> coinList = new ArrayList<>();

    // 👉 1. បង្កើត Interface សម្រាប់ស្តាប់ការចុច
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(CoinModel coin);
    }

    // 👉 2. method សម្រាប់ឱ្យគេហៅប្រើពីខាងក្រៅ
    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setCoins(List<CoinModel> coins) {
        this.coinList = coins;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CoinViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCoinBinding binding = ItemCoinBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false
        );
        return new CoinViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull CoinViewHolder holder, int position) {
        CoinModel coin = coinList.get(position);

        // ដាក់ទិន្នន័យ
        holder.binding.tvSymbol.setText(coin.getSymbol().toUpperCase());
        holder.binding.tvName.setText(coin.getName());
        holder.binding.tvPrice.setText("$ " + coin.getCurrentPrice());

        // គណនាពណ៌ (បៃតង ឬ ក្រហម)
        double change = coin.getPriceChangePercentage24h();
        holder.binding.tvChange.setText(String.format("%.2f%%", change));

        if (change > 0) {
            holder.binding.tvChange.setTextColor(Color.parseColor("#00E676")); // Green
        } else {
            holder.binding.tvChange.setTextColor(Color.parseColor("#FF5252")); // Red
        }

        // Load រូបភាព
        Glide.with(holder.itemView.getContext())
                .load(coin.getImage())
                .into(holder.binding.ivCoin);

        // 👉 3. ដាក់ Event Click ឱ្យ Item ទាំងមូល
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(coin);
            }
        });
    }

    @Override
    public int getItemCount() {
        return coinList.size();
    }

    static class CoinViewHolder extends RecyclerView.ViewHolder {
        ItemCoinBinding binding;
        public CoinViewHolder(@NonNull ItemCoinBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
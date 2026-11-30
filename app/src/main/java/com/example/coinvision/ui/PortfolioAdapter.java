package com.example.coinvision.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.coinvision.databinding.ItemCoinBinding;
import com.example.coinvision.model.PortfolioEntity;

import java.util.ArrayList;
import java.util.List;

public class PortfolioAdapter extends RecyclerView.Adapter<PortfolioAdapter.PortfolioViewHolder> {

    private List<PortfolioEntity> coinList = new ArrayList<>();

    // 👉 1. បង្កើត Interface សម្រាប់ចាប់ការចុចយូរ (Delete)
    public interface OnItemLongClickListener {
        void onItemLongClick(PortfolioEntity coin);
    }

    private OnItemLongClickListener longListener;

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longListener = listener;
    }

    public void setCoins(List<PortfolioEntity> coins) {
        this.coinList = coins;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PortfolioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemCoinBinding binding = ItemCoinBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false
        );
        return new PortfolioViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull PortfolioViewHolder holder, int position) {
        PortfolioEntity coin = coinList.get(position);

        // ដាក់ទិន្នន័យ
        holder.binding.tvName.setText(coin.name);
        holder.binding.tvSymbol.setText(coin.symbol.toUpperCase());
        holder.binding.tvPrice.setText(String.format("$ %,.2f", coin.price));

        // លាក់ភាគរយចោល (ព្រោះក្នុង DB អត់បាន Save ទុក)
        holder.binding.tvChange.setVisibility(View.GONE);

        // Load រូបភាព
        Glide.with(holder.itemView.getContext())
                .load(coin.image)
                .into(holder.binding.ivCoin);

        // 👉 2. ដាក់ Event Long Click (ចុចយូរ)
        holder.itemView.setOnLongClickListener(v -> {
            if (longListener != null) {
                longListener.onItemLongClick(coin);
            }
            return true; // return true ដើម្បីកុំឱ្យវាច្រឡំជាមួយការ Click ធម្មតា
        });
    }

    @Override
    public int getItemCount() {
        return coinList.size();
    }

    static class PortfolioViewHolder extends RecyclerView.ViewHolder {
        ItemCoinBinding binding;
        public PortfolioViewHolder(@NonNull ItemCoinBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
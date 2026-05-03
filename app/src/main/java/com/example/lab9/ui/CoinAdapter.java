package com.example.lab9.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.lab9.R;
import com.example.lab9.model.Coin;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.List;

public class CoinAdapter extends RecyclerView.Adapter<CoinAdapter.CoinViewHolder> {
    private List<Coin> coins = new ArrayList<>();

    public void setCoins(List<Coin> coins) {
        this.coins = coins;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CoinViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_coin, parent, false);
        return new CoinViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CoinViewHolder holder, int position) {
        Coin coin = coins.get(position);
        holder.name.setText(coin.getName());
        holder.price.setText(String.format("$%.2f", coin.getCurrentPrice()));
        Picasso.get().load(coin.getImageUrl()).into(holder.icon);
    }

    @Override
    public int getItemCount() { return coins.size(); }

    static class CoinViewHolder extends RecyclerView.ViewHolder {
        TextView name, price;
        ImageView icon;
        public CoinViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.coinName);
            price = itemView.findViewById(R.id.coinPrice);
            icon = itemView.findViewById(R.id.coinIcon);
        }
    }
}
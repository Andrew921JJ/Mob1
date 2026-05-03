package com.example.lab9;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.lab9.ui.CoinAdapter;
import com.example.lab9.viewmodel.CoinViewModel;

public class MainActivity extends AppCompatActivity {
    private CoinViewModel viewModel;
    private CoinAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CoinAdapter();
        recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(CoinViewModel.class);
        viewModel.getAllCoins().observe(this, coins -> {
            if (coins != null) {
                adapter.setCoins(coins);
            }
        });
    }
}
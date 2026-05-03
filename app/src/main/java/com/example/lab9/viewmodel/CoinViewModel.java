package com.example.lab9.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.lab9.model.Coin;
import com.example.lab9.repository.CoinRepository;
import java.util.List;

public class CoinViewModel extends AndroidViewModel {
    private CoinRepository repository;
    private LiveData<List<Coin>> allCoins;

    public CoinViewModel(@NonNull Application application) {
        super(application);
        repository = new CoinRepository(application);
        allCoins = repository.getAllCoins();
    }

    public LiveData<List<Coin>> getAllCoins() {
        return allCoins;
    }

    public void refresh() {
        repository.refreshCoins();
    }
}
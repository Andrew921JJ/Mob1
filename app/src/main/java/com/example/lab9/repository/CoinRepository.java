package com.example.lab9.repository;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.lab9.db.AppDatabase;
import com.example.lab9.db.CoinDao;
import com.example.lab9.model.Coin;
import com.example.lab9.network.CoinApiService;
import com.example.lab9.network.RetrofitClient;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CoinRepository {
    private CoinDao coinDao;
    private CoinApiService apiService;

    public CoinRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        coinDao = db.coinDao();
        apiService = RetrofitClient.getClient().create(CoinApiService.class);
    }

    public LiveData<List<Coin>> getAllCoins() {
        refreshCoins();
        return coinDao.getAllCoins();
    }

    public void refreshCoins() {
        apiService.getTopCoins("usd", "market_cap_desc", 50, 1, false)
                .enqueue(new Callback<List<Coin>>() {
                    @Override
                    public void onResponse(Call<List<Coin>> call, Response<List<Coin>> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            new Thread(() -> coinDao.insertCoins(response.body())).start();
                        }
                    }
                    @Override
                    public void onFailure(Call<List<Coin>> call, Throwable t) {}
                });
    }
}

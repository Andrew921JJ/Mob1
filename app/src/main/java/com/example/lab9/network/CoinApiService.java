package com.example.lab9.network;

import com.example.lab9.model.Coin;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface CoinApiService {
    @GET("api/v3/coins/markets")
    Call<List<Coin>> getTopCoins(
            @Query("vs_currency") String currency,
            @Query("order") String order,
            @Query("per_page") int perPage,
            @Query("page") int page,
            @Query("sparkline") boolean sparkline
    );
}
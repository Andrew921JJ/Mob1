package com.example.lab9.db;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.example.lab9.model.Coin;
import java.util.List;

@Dao
public interface CoinDao {
    @Query("SELECT * FROM coins ORDER BY currentPrice DESC")
    LiveData<List<Coin>> getAllCoins();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertCoins(List<Coin> coins);
}

package com.example.lab9.db;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.lab9.model.Coin;

@Database(entities = {Coin.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance;
    public abstract CoinDao coinDao();

    public static synchronized AppDatabase getInstance(Context context) {
        // 1. Добавляем проверку на null для тестов
        if (context == null) {
            return null;
        }

        if (instance == null) {
            // 2. Добавляем проверку, чтобы getApplicationContext() не вернул null у мока
            Context appContext = context.getApplicationContext();
            if (appContext == null) {
                appContext = context; // Используем сам объект, если getApplicationContext пустой
            }

            instance = Room.databaseBuilder(appContext,
                            AppDatabase.class, "crypto_database")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}

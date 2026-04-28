package com.example.lab8;

import android.util.Log;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.security.ProviderInstaller;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Cache;


public class MainActivity extends AppCompatActivity {

    private TextView tvResult;
    private TextView tvBreedName;
    private TextView tvBreedDescription;
    private  OkHttpClient client;
    private final String API_KEY = "live_hmsAyF5uzqrABoCvfKTyHbCc38mrRqgVkVHu6S2A0fXmWuLuqyt0OF0sEGcWtI8t";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        int cacheSize = 10 * 1024 * 1024; // 10 Мегабайт
        Cache cache = new Cache(getCacheDir(), cacheSize);

        // 3. Создаем клиент с поддержкой кэша
        client = new OkHttpClient.Builder()
                .cache(cache)
                .build();

        tvResult = findViewById(R.id.tv_result);
        tvBreedName = findViewById(R.id.tv_breed_name);
        tvBreedDescription = findViewById(R.id.tv_breed_description);
        Button btnFetch = findViewById(R.id.btn_fetch_data);

        btnFetch.setOnClickListener(v -> fetchCatAndShow());

        try {
            ProviderInstaller.installIfNeeded(getApplicationContext());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void fetchCatAndShow() {
        Request request = new Request.Builder()
                .url("https://api.thecatapi.com/v1/images/search?has_breeds=1")
                .addHeader("x-api-key", API_KEY)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                runOnUiThread(() -> tvResult.setText("Ошибка сети: " + e.getMessage()));
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful() && response.body() != null) {
                    final String jsonResponse = response.body().string();

                    runOnUiThread(() -> {
                        tvResult.setText(jsonResponse);
                    });

                    try {
                        JSONArray jsonArray = new JSONArray(jsonResponse);
                        if (jsonArray.length() > 0) {
                            JSONObject catObject = jsonArray.getJSONObject(0);
                            JSONArray breeds = catObject.optJSONArray("breeds");

                            if (breeds != null && breeds.length() > 0) {
                                JSONObject breedInfo = breeds.getJSONObject(0);

                                // Достаем имя и описание
                                String breedName = breedInfo.getString("name");
                                String description = breedInfo.optString("description", "Описание отсутствует.");

                                runOnUiThread(() -> {
                                    tvBreedName.setText(breedName);
                                    tvBreedDescription.setText(description);
                                });
                            } else {
                                runOnUiThread(() -> {
                                    tvBreedName.setText("Обычный котик");
                                    tvBreedDescription.setText("К сожалению, API не предоставило описание для этого пушистика.");
                                });
                            }
                        }
                    } catch (JSONException e) {
                        Log.e("JSON_ERROR", "Ошибка парсинга", e);
                    }
                }
            }
        });
    }
}
package com.example.project;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private static final int REQUEST_CODE_SECOND = 1;
    private static final int REQUEST_CODE_THIRD = 2;

    private EditText editTextMessage;
    private EditText editTextNumber;
    private TextView textViewResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.d(TAG, "onCreate called");

        // Инициализация элементов
        editTextMessage = findViewById(R.id.editTextMessage);
        editTextNumber = findViewById(R.id.editTextNumber);
        textViewResult = findViewById(R.id.textViewResult);

        Button buttonToSecond = findViewById(R.id.buttonToSecond);
        Button buttonToThird = findViewById(R.id.buttonToThird);

        // Явный Intent в SecondActivity
        buttonToSecond.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d(TAG, "=== ЯВНЫЙ INTENT ===");
                sendExplicitIntent(SecondActivity.class, REQUEST_CODE_SECOND);
            }
        });

        // Явный Intent в ThirdActivity
        buttonToThird.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.d(TAG, "=== ЯВНЫЙ INTENT ===");
                sendExplicitIntent(ThirdActivity.class, REQUEST_CODE_THIRD);
            }
        });

        // 1. Открыть браузер
        Button buttonBrowser = findViewById(R.id.buttonOpenBrowser);
        buttonBrowser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(TAG, "=== НЕЯВНЫЙ INTENT: Открыть браузер ===");
                openBrowser();
            }
        });

        // 2. Открыть набор номера
        Button buttonDialer = findViewById(R.id.buttonOpenDialer);
        buttonDialer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(TAG, "=== НЕЯВНЫЙ INTENT: Открыть набор номера ===");
                openDialer();
            }
        });

        // 3. Поделиться текстом
        Button buttonShare = findViewById(R.id.buttonShare);
        buttonShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(TAG, "=== НЕЯВНЫЙ INTENT: Поделиться ===");
                shareText();
            }
        });

        // 4. Открыть карту
        Button buttonMap = findViewById(R.id.buttonOpenMap);
        buttonMap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d(TAG, "=== НЕЯВНЫЙ INTENT: Открыть карту ===");
                openMap();
            }
        });
    }

    // Метод для отправки явного Intent
    private void sendExplicitIntent(Class<?> targetActivity, int requestCode) {
        String message = editTextMessage.getText().toString().trim();
        String numberStr = editTextNumber.getText().toString().trim();

        if (message.isEmpty()) {
            Toast.makeText(this, "Введите сообщение", Toast.LENGTH_SHORT).show();
            return;
        }

        if (numberStr.isEmpty()) {
            Toast.makeText(this, "Введите число", Toast.LENGTH_SHORT).show();
            return;
        }

        int number = Integer.parseInt(numberStr);

        Log.d(TAG, "ЯВНЫЙ INTENT: отправка в " + targetActivity.getSimpleName() +
                ", данные: message=" + message + ", number=" + number);

        // СОЗДАНИЕ ЯВНОГО INTENT
        Intent intent = new Intent(MainActivity.this, targetActivity);
        intent.putExtra("message", message);
        intent.putExtra("number", number);
        intent.putExtra("sender", "MainActivity");
        intent.putExtra("timestamp", System.currentTimeMillis());

        startActivityForResult(intent, requestCode);
    }

    // НЕЯВНЫЙ INTENT: Открыть браузер
    private void openBrowser() {
        String url = "https://www.google.com";

        // СОЗДАНИЕ НЕЯВНОГО INTENT
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse(url));

        // Проверяем, есть ли приложение, которое может обработать этот Intent
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
            Log.d(TAG, "НЕЯВНЫЙ INTENT: открыт браузер с URL: " + url);
        } else {
            Toast.makeText(this, "Нет приложения для открытия браузера", Toast.LENGTH_SHORT).show();
            Log.e(TAG, "Нет приложения для обработки ACTION_VIEW");
        }
    }

    // НЕЯВНЫЙ INTENT: Открыть набор номера
    private void openDialer() {
        String phoneNumber = "+123456789";

        // СОЗДАНИЕ НЕЯВНОГО INTENT
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + phoneNumber));

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
            Log.d(TAG, "НЕЯВНЫЙ INTENT: открыт набор номера: " + phoneNumber);
        } else {
            Toast.makeText(this, "Нет приложения для набора номера", Toast.LENGTH_SHORT).show();
            Log.e(TAG, "Нет приложения для обработки ACTION_DIAL");
        }
    }

    // НЕЯВНЫЙ INTENT: Поделиться текстом
    private void shareText() {
        String shareText = editTextMessage.getText().toString().trim();
        if (shareText.isEmpty()) {
            shareText = "Привет! Это текст из моего приложения";
        }

        // СОЗДАНИЕ НЕЯВНОГО INTENT
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, shareText);
        intent.putExtra(Intent.EXTRA_SUBJECT, "Поделиться из приложения");

        // Создаем диалог выбора приложения
        Intent chooser = Intent.createChooser(intent, "Поделиться через");

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(chooser);
            Log.d(TAG, "НЕЯВНЫЙ INTENT: открыт диалог для шаринга текста: " + shareText);
        } else {
            Toast.makeText(this, "Нет приложения для шаринга", Toast.LENGTH_SHORT).show();
            Log.e(TAG, "Нет приложения для обработки ACTION_SEND");
        }
    }

    // НЕЯВНЫЙ INTENT: Открыть карту
    private void openMap() {
        // Координаты (например, Москва, Красная площадь)
        String latitude = "55.7539";
        String longitude = "37.6208";

        // СОЗДАНИЕ НЕЯВНОГО INTENT
        Uri location = Uri.parse("geo:" + latitude + "," + longitude + "?q=" + latitude + "," + longitude);
        Intent intent = new Intent(Intent.ACTION_VIEW, location);

        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
            Log.d(TAG, "НЕЯВНЫЙ INTENT: открыта карта с координатами: " + latitude + ", " + longitude);
        } else {
            Toast.makeText(this, "Нет приложения для открытия карты", Toast.LENGTH_SHORT).show();
            Log.e(TAG, "Нет приложения для обработки geo URI");
        }
    }

    // Получение результата из явных Intent
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && data != null) {
            String returnedData = data.getStringExtra("returned_data");
            String fromActivity = data.getStringExtra("from_activity");

            Log.d(TAG, "Получены данные из " + fromActivity + ": " + returnedData);

            String resultText = "Возвращено из " + fromActivity + ": " + returnedData;
            textViewResult.setText(resultText);
            textViewResult.setVisibility(View.VISIBLE);

            Toast.makeText(this, "Получено: " + returnedData, Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy called");
    }
}
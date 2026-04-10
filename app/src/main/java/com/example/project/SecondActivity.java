package com.example.project;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private static final String TAG = "SecondActivity";
    private EditText editTextReturn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        Log.d(TAG, "onCreate called");

        // Получаем данные из Intent
        Intent intent = getIntent();
        String message = intent.getStringExtra("message");
        int number = intent.getIntExtra("number", 0);
        String sender = intent.getStringExtra("sender");
        long timestamp = intent.getLongExtra("timestamp", 0);

        // Отображаем полученные данные
        TextView textViewData = findViewById(R.id.textViewData);
        String displayText = "Полученные данные:\n\n" +
                "Отправитель: " + sender + "\n" +
                "Сообщение: " + message + "\n" +
                "Число: " + number + "\n" +
                "Время: " + new java.util.Date(timestamp).toString();
        textViewData.setText(displayText);

        Log.d(TAG, "Получены данные: message=" + message +
                ", number=" + number +
                ", sender=" + sender);

        // Поле для ввода данных для возврата
        editTextReturn = findViewById(R.id.editTextReturn);

        // Кнопка для возврата с данными
        Button buttonBack = findViewById(R.id.buttonBack);
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                returnData();
            }
        });
    }

    // Метод для возврата данных в MainActivity
    private void returnData() {
        String returnText = editTextReturn.getText().toString().trim();

        if (returnText.isEmpty()) {
            returnText = "Нет данных для возврата";
        }

        Log.d(TAG, "Возвращаем данные в MainActivity: " + returnText);

        // Создаем Intent для возврата данных
        Intent resultIntent = new Intent();
        resultIntent.putExtra("returned_data", returnText);
        resultIntent.putExtra("from_activity", "SecondActivity");

        setResult(RESULT_OK, resultIntent);
        finish(); // Закрываем активность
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
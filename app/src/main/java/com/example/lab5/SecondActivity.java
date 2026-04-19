package com.example.lab5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    private boolean isCompleted = false;
    private HomeSpaceService mService;
    private boolean mBound = false;

    // Подключаемся к сервису, чтобы обновлять уведомления
    private ServiceConnection connection = new ServiceConnection() {
        @Override
        public void onServiceConnected(ComponentName className, IBinder service) {
            HomeSpaceService.LocalBinder binder = (HomeSpaceService.LocalBinder) service;
            mService = binder.getService();
            mBound = true;
        }

        @Override
        public void onServiceDisconnected(ComponentName arg0) {
            mBound = false;
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvTitle = findViewById(R.id.tv_task_title);
        TextView tvStatus = findViewById(R.id.tv_task_status);
        Button btnChangeStatus = findViewById(R.id.btn_change_status);

        String taskName = getIntent().getStringExtra("task_key");
        tvTitle.setText(taskName != null ? taskName : "Задача");

        // Привязываемся к сервису
        Intent intent = new Intent(this, HomeSpaceService.class);
        bindService(intent, connection, Context.BIND_AUTO_CREATE);

        btnChangeStatus.setOnClickListener(v -> {
            isCompleted = !isCompleted;
            String statusText = isCompleted ? "Выполнено" : "В процессе";

            tvStatus.setText("Статус: " + statusText);

            // ОБНОВЛЯЕМ УВЕДОМЛЕНИЕ (Твоя идея!)
            if (mBound) {
                mService.updateNotification("Задача [" + tvTitle.getText() + "] — " + statusText);
            }
        });

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mBound) {
            unbindService(connection);
            mBound = false;
        }
    }
}
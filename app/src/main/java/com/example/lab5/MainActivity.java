package com.example.lab5;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private HomeSpaceService mService;
    private boolean mBound = false;

    // Мост для связи с Bound Service (Задание 3)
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
        setContentView(R.layout.activity_main);

        // 1. Инициализация View
        TextView textView = findViewById(R.id.first_activity_text_view);
        EditText etTaskName = findViewById(R.id.et_task_name);
        Button btnAddTask = findViewById(R.id.btn_add_task);
        Button btnGoToTasks = findViewById(R.id.btn_go_to_tasks);

        // Старый переход по клику на текст
        textView.setOnClickListener(moveToNextScreen());

        // 2. Добавление задачи + Автоматический запуск сервиса
        btnAddTask.setOnClickListener(v -> {
            String task = etTaskName.getText().toString();
            if (!task.isEmpty()) {
                // Запускаем сервис и передаем задачу через Intent для мгновенного обновления
                Intent serviceIntent = new Intent(this, HomeSpaceService.class);
                serviceIntent.putExtra("initial_task", task);
                ContextCompat.startForegroundService(this, serviceIntent);

                // Привязываемся к сервису для дальнейшего взаимодействия
                bindService(serviceIntent, connection, Context.BIND_AUTO_CREATE);

                // Переход на экран задачи
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                intent.putExtra("task_key", task);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Введите название задачи", Toast.LENGTH_SHORT).show();
            }
        });

        // 3. Просто переход к списку задач
        btnGoToTasks.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("task_key", "Просмотр текущих задач");
            startActivity(intent);
        });

        // 4. Ручное управление (для требований лабы)
        findViewById(R.id.btn_start_service).setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeSpaceService.class);
            ContextCompat.startForegroundService(this, intent);
            bindService(intent, connection, Context.BIND_AUTO_CREATE);
            Toast.makeText(this, "Мониторинг запущен", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_stop_service).setOnClickListener(v -> stopMyService());

        findViewById(R.id.btn_get_status).setOnClickListener(v -> {
            if (mBound) {
                Toast.makeText(this, mService.getStatus(), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Сервис не активен", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void stopMyService() {
        if (mBound) {
            unbindService(connection);
            mBound = false;
        }
        stopService(new Intent(this, HomeSpaceService.class));
        Toast.makeText(this, "Мониторинг остановлен", Toast.LENGTH_SHORT).show();
    }

    private View.OnClickListener moveToNextScreen() {
        return view -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("transmittedString", "HomeSpace Activity");
            startActivity(intent);
        };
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
package com.example.lab5;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

public class HomeSpaceService extends Service {
    private static final String CHANNEL_ID = "HomeSpaceSyncChannel";
    private final IBinder binder = new LocalBinder();
    private boolean isRunning = false;

    // Класс для связи Activity с сервисом (Bound Service)
    public class LocalBinder extends Binder {
        public HomeSpaceService getService() {
            return HomeSpaceService.this;
        }
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return binder;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        isRunning = true;
        createNotificationChannel();

        // 1. Извлекаем название задачи, если оно было передано
        String initialTask = (intent != null) ? intent.getStringExtra("initial_task") : null;

        // Формируем текст: если задача есть — пишем её, если нет — стандартную фразу
        String statusMessage = (initialTask != null)
                ? "Мониторинг задачи: " + initialTask
                : "Синхронизация данных...";

        // 2. Создаем уведомление с актуальным текстом
        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("HomeSpace Tracker")
                .setContentText(statusMessage)
                .setSmallIcon(android.R.drawable.stat_notify_sync) // Стандартная иконка синхронизации
                .setOngoing(true) // Чтобы пользователь не мог смахнуть его
                .build();

        // 3. Запуск в режиме Foreground (ID должен быть 1, как в методе updateNotification)
        startForeground(1, notification);

        // 4. Имитация фоновой задачи (пункт 1 задания)
        // Мы запускаем поток только один раз
        new Thread(() -> {
            Log.d("HomeSpaceService", "Поток мониторинга запущен");
            while (isRunning) {
                try {
                    Log.d("HomeSpaceService", "Фоновая работа: проверка статуса задач...");
                    Thread.sleep(5000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            Log.d("HomeSpaceService", "Поток мониторинга остановлен");
        }).start();

        // START_STICKY заставит систему пересоздать сервис, если он будет убит из-за нехватки памяти
        return START_STICKY;
    }

    // Метод для получения данных из Activity (пункт 3 задания)
    public String getStatus() {
        return "Сервис работает: данные актуальны";
    }

    @Override
    public void onDestroy() {
        // Завершение работы (пункт 4 задания)
        isRunning = false;
        super.onDestroy();
        Log.d("HomeSpaceService", "Сервис остановлен");
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, "Sync Channel", NotificationManager.IMPORTANCE_DEFAULT
            );
            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }


    // Добавь этот метод внутрь класса HomeSpaceService
    public void updateNotification(String taskStatus) {
        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("HomeSpace Tracker")
                .setContentText(taskStatus) // Здесь будет текст о задачах
                .setSmallIcon(android.R.drawable.stat_notify_sync)
                .setOngoing(true)
                .build();

        NotificationManager manager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (manager != null) {
            manager.notify(1, notification); // ID должен быть таким же, как в startForeground
        }
    }
}
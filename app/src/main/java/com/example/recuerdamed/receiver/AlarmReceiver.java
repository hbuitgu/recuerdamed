package com.example.recuerdamed.receiver;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.example.recuerdamed.R;
import com.example.recuerdamed.ReminderAlertActivity;

public class AlarmReceiver extends BroadcastReceiver {
    
    private static final String CHANNEL_ID = "MedicationReminders";

    @Override
    public void onReceive(Context context, Intent intent) {
        String name = intent.getStringExtra("med_name");
        String dose = intent.getStringExtra("med_dose");
        String photo = intent.getStringExtra("med_photo");

        createNotificationChannel(context);

        // Intent para abrir la actividad de alerta visual
        Intent alertIntent = new Intent(context, ReminderAlertActivity.class);
        alertIntent.putExtra("med_name", name);
        alertIntent.putExtra("med_dose", dose);
        alertIntent.putExtra("med_photo", photo);
        alertIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);

        // Notificación de alta prioridad
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                .setContentTitle("¡Hora de tu medicina!")
                .setContentText("Toma: " + name)
                .setPriority(NotificationCompat.PRIORITY_MAX)
                .setCategory(NotificationCompat.CATEGORY_ALARM)
                .setAutoCancel(true)
                .setFullScreenIntent(PendingIntent.getActivity(context, 0, alertIntent, PendingIntent.FLAG_IMMUTABLE), true);

        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
        
        // También lanzamos la actividad directamente para asegurar que se vea
        context.startActivity(alertIntent);
    }

    private void createNotificationChannel(Context context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Recordatorios de Medicamentos";
            String description = "Notificaciones para la toma de remedios";
            int importance = NotificationManager.IMPORTANCE_HIGH;
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);
            
            NotificationManager notificationManager = context.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }
    }
}

/*
package com.dombo.xhalungaapp.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.dombo.xhalungaapp.MainActivity;
import com.dombo.xhalungaapp.R;

public class NotificationHelper {
    private static final String CHANNEL_ID = "xhalunga_channel";
    private static final String CHANNEL_NAME = "Xhalunga App Notifications";
    private Context context;
    private NotificationManager notificationManager;

    public NotificationHelper(Context context) {
        this.context = context;
        createNotificationChannel();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    CHANNEL_NAME,
                    NotificationManager.IMPORTANCE_HIGH
            );
            channel.setDescription("Notificações do Xhalunga App");

            notificationManager = context.getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        } else {
            notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        }
    }

    public void sendNotification(String title, String message, Class<?> targetActivity) {
        Intent intent = new Intent(context, targetActivity);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_restaurant)
                .setContentTitle(title)
                .setContentText(message)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(message))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setContentIntent(pendingIntent)
                .setAutoCancel(true);

        notificationManager.notify((int) System.currentTimeMillis(), builder.build());
    }

    public void sendOrderNotification(String orderId, String status) {
        String title = "Atualização do Pedido";
        String message = "Seu pedido #" + orderId + " está: " + status;
        sendNotification(title, message, MainActivity.class);
    }

    public void sendDeliveryNotification(String message) {
        sendNotification("Nova Entrega Disponível", message, DeliveryDashboardActivity.class);
    }
}


 */


package com.dombo.xhalungaapp.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.dombo.xhalungaapp.MainActivity;
import com.dombo.xhalungaapp.R;

public class NotificationHelper {
    private static final String CHANNEL_ID = "xhalunga_channel";
    private static final String CHANNEL_NAME = "Xhalunga App Notifications";
    private Context context;
    private NotificationManager notificationManager;

    public NotificationHelper(Context context) {
        this.context = context;
        createNotificationChannel();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    CHANNEL_NAME,
                    NotificationManager.IMPORTANCE_HIGH
            );
            channel.setDescription("Notificações do Xhalunga App");
            channel.enableVibration(true);
            channel.setVibrationPattern(new long[]{100, 200, 300, 400, 500});

            notificationManager = context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(channel);
            }
        } else {
            notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        }
    }

    public void sendNotification(String title, String message, Class<?> targetActivity) {
        try {
            Intent intent = new Intent(context, targetActivity);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            int flags = PendingIntent.FLAG_UPDATE_CURRENT;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                flags |= PendingIntent.FLAG_IMMUTABLE;
            }

            PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, flags);

            int notificationId = (int) System.currentTimeMillis();

            NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                    .setSmallIcon(getNotificationIcon())
                    .setContentTitle(title)
                    .setContentText(message)
                    .setStyle(new NotificationCompat.BigTextStyle().bigText(message))
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setContentIntent(pendingIntent)
                    .setAutoCancel(true)
                    .setVibrate(new long[]{100, 200, 300, 400, 500});

            if (notificationManager != null) {
                notificationManager.notify(notificationId, builder.build());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private int getNotificationIcon() {
        // Tente usar o ícone do app, se não existir use um padrão
        try {
            return R.drawable.ic_restaurant;
        } catch (Exception e) {
            return android.R.drawable.ic_dialog_info;
        }
    }

    public void sendOrderNotification(String orderId, String status) {
        String title = "Atualização do Pedido";
        String message = "Seu pedido #" + (orderId != null ? orderId.substring(0, Math.min(8, orderId.length())) : "") + " está: " + status;
        sendNotification(title, message, MainActivity.class);
    }

    public void sendDeliveryNotification(String message) {
        // Use MainActivity como fallback se DeliveryDashboardActivity não existir
        sendNotification("Nova Entrega Disponível", message, MainActivity.class);
    }

    public void sendGeneralNotification(String title, String message) {
        sendNotification(title, message, MainActivity.class);
    }
}

package com.example.vmaxnet;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;

public class VmaxFirebaseMessagingService extends FirebaseMessagingService {
    private static final String CHANNEL_ID = "chat_support_messages";

    @Override
    public void onNewToken(String token) {
        super.onNewToken(token);
        AppPrefs.setPushFcmToken(this, token);
        PushRegistrationHelper.registerIfPossible(
                this,
                AppPrefs.getBackgroundAuthToken(this),
                AppPrefs.getSelectedContrato(this)
        );
    }

    @Override
    public void onMessageReceived(RemoteMessage message) {
        super.onMessageReceived(message);
        if (!AppPrefs.isNotificationsEnabled(this)) return;

        String title = "";
        String body = "";

        if (message.getNotification() != null) {
            if (message.getNotification().getTitle() != null) title = message.getNotification().getTitle().trim();
            if (message.getNotification().getBody() != null) body = message.getNotification().getBody().trim();
        }

        if (title.isEmpty()) title = message.getData().getOrDefault("title", "").trim();
        if (body.isEmpty()) body = message.getData().getOrDefault("body", "").trim();

        if (title.isEmpty()) title = "Atendimento VMAXNET";
        if (body.isEmpty()) body = "Voce recebeu uma nova mensagem no chat.";

        showNotification(title, body);
    }

    private void showNotification(String title, String body) {
        ensureChannel();

        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("open_support_chat", true);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);

        PendingIntent pendingIntent = PendingIntent.getActivity(
                this,
                0,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(body))
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .setContentIntent(pendingIntent);

        try {
            NotificationManagerCompat.from(this).notify((int) (System.currentTimeMillis() % Integer.MAX_VALUE), builder.build());
        } catch (SecurityException ignored) {
        }
    }

    private void ensureChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return;

        NotificationManager manager = getSystemService(NotificationManager.class);
        if (manager == null) return;

        NotificationChannel channel = manager.getNotificationChannel(CHANNEL_ID);
        if (channel != null) return;

        NotificationChannel newChannel = new NotificationChannel(
                CHANNEL_ID,
                "Mensagens de atendimento",
                NotificationManager.IMPORTANCE_HIGH
        );
        newChannel.setDescription("Notificacoes de novas mensagens do suporte no chat.");
        manager.createNotificationChannel(newChannel);
    }
}


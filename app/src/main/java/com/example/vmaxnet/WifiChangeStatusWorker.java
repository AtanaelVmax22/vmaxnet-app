package com.example.vmaxnet;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import org.json.JSONObject;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class WifiChangeStatusWorker extends Worker {
    private static final String KEY_REQUEST_ID = "request_id";
    private static final String KEY_CONTRATO = "contrato";
    private static final String WATCH_TAG = "wifi_change_watch";
    private static final String CHANNEL_ID = "wifi_change_updates";
    private static final int NOTIFICATION_ID_BASE = 980100;

    public WifiChangeStatusWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    public static void enqueue(Context context, String requestId) {
        enqueue(context, requestId, "", 20L);
    }

    public static void enqueue(Context context, String requestId, long delaySeconds) {
        enqueue(context, requestId, "", delaySeconds);
    }

    public static void enqueue(Context context, String requestId, String contrato) {
        enqueue(context, requestId, contrato, 20L);
    }

    public static void enqueue(Context context, String requestId, String contrato, long delaySeconds) {
        String rid = requestId == null ? "" : requestId.trim();
        String contratoId = contrato == null ? "" : contrato.trim();
        if (rid.isEmpty() && contratoId.isEmpty()) return;

        long safeDelay = Math.max(15L, delaySeconds);
        Data input = new Data.Builder()
                .putString(KEY_REQUEST_ID, rid)
                .putString(KEY_CONTRATO, contratoId)
                .build();

        OneTimeWorkRequest request = new OneTimeWorkRequest.Builder(WifiChangeStatusWorker.class)
                .setInputData(input)
                .setInitialDelay(safeDelay, TimeUnit.SECONDS)
                .addTag(WATCH_TAG)
                .build();

        WorkManager.getInstance(context.getApplicationContext())
                .enqueueUniqueWork(uniqueName(rid, contratoId), ExistingWorkPolicy.REPLACE, request);
    }

    public static void cancelAll(Context context) {
        WorkManager.getInstance(context.getApplicationContext()).cancelAllWorkByTag(WATCH_TAG);
    }

    @NonNull
    @Override
    public Result doWork() {
        Context context = getApplicationContext();
        if (!AppPrefs.isNotificationsEnabled(context)) {
            return Result.success();
        }

        String requestId = getInputData().getString(KEY_REQUEST_ID);
        if (requestId == null) requestId = "";
        requestId = requestId.trim();
        String contrato = getInputData().getString(KEY_CONTRATO);
        if (contrato == null) contrato = "";
        contrato = contrato.trim();
        if (requestId.isEmpty() && contrato.isEmpty()) {
            return Result.success();
        }

        String authToken = AppPrefs.getAuthToken(context);
        if (authToken == null || authToken.trim().isEmpty()) {
            authToken = AppPrefs.getBackgroundAuthToken(context);
        }
        if (authToken == null || authToken.trim().isEmpty()) {
            enqueue(context, requestId, contrato, 300L);
            return Result.success();
        }

        try {
            ApiClient.ApiResponse response = null;
            if (!requestId.isEmpty()) {
                response = ApiClient.statusTrocaSenhaWifi(authToken, requestId);
            }
            if ((response == null || response.statusCode == 404 || !response.isSuccessful()) && !contrato.isEmpty()) {
                response = ApiClient.statusAtualTrocaSenhaWifi(authToken, contrato);
            }

            if (response == null) {
                enqueue(context, requestId, contrato, 60L);
                return Result.success();
            }

            if (response.statusCode == 401) {
                AppPrefs.setBackgroundAuthToken(context, "");
                AppPrefs.clearWifiChangeWatchState(context);
                return Result.success();
            }
            if (!response.isSuccessful()) {
                enqueue(context, requestId, contrato, 60L);
                return Result.success();
            }

            JSONObject json = response.json == null ? new JSONObject() : response.json;
            boolean hasRequest = json.optBoolean("has_request", true);
            String resolvedRequestId = firstNonBlank(json.optString("request_id"), requestId);
            String status = normalizeStatus(firstNonBlank(json.optString("status"), json.optString("status_human")));
            String message = firstNonBlank(json.optString("message"), json.optString("detail"), json.optString("error"));
            boolean supportEscalated = json.optBoolean("support_escalated", false);

            if (!hasRequest) {
                String signatureId = firstNonBlank(requestId, "contrato:" + contrato);
                notifyIfNeeded(
                        context,
                        signatureId,
                        "succeeded",
                        "Sua solicitacao de Wi-Fi foi finalizada. Toque para conferir no app."
                );
                return Result.success();
            }

            if (isResolved(status, message, supportEscalated)) {
                notifyIfNeeded(context, resolvedRequestId.isEmpty() ? requestId : resolvedRequestId, status, message);
                return Result.success();
            }

            enqueue(context, resolvedRequestId.isEmpty() ? requestId : resolvedRequestId, contrato, 60L);
            return Result.success();
        } catch (Exception ignored) {
            enqueue(context, requestId, contrato, 60L);
            return Result.success();
        }
    }

    private static String uniqueName(String requestId, String contrato) {
        if (requestId != null && !requestId.trim().isEmpty()) {
            return WATCH_TAG + "_" + requestId.trim();
        }
        if (contrato != null && !contrato.trim().isEmpty()) {
            return WATCH_TAG + "_contrato_" + contrato.trim();
        }
        return WATCH_TAG + "_default";
    }

    private static String firstNonBlank(String... values) {
        if (values == null) return "";
        for (String value : values) {
            if (value == null) continue;
            String cleaned = value.trim();
            if (!cleaned.isEmpty()) return cleaned;
        }
        return "";
    }

    private static String normalizeStatus(String statusRaw) {
        String status = statusRaw == null ? "" : statusRaw.trim().toLowerCase(Locale.ROOT);
        if (status.isEmpty()) return "";
        if ("succeeded".equals(status) || status.contains("conclu")) return "succeeded";
        if ("rejected".equals(status) || status.contains("rejeit")) return "rejected";
        if ("running".equals(status) || status.contains("execut")) return "running";
        if ("queued".equals(status) || status.contains("fila")) return "queued";
        if ("failed".equals(status) || status.contains("falh")) return "failed";
        return status;
    }

    private static boolean isResolved(String statusRaw, String messageRaw, boolean supportEscalated) {
        String status = normalizeStatus(statusRaw);
        if ("succeeded".equals(status) || "rejected".equals(status)) return true;
        if ("queued".equals(status) || "running".equals(status)) return false;
        if ("failed".equals(status)) {
            if (supportEscalated) return false;
            String msg = messageRaw == null ? "" : messageRaw.trim().toLowerCase(Locale.ROOT);
            return !(msg.contains("suporte")
                    || msg.contains("manual")
                    || msg.contains("nao foi possivel realizar a alteracao automaticamente"));
        }
        return false;
    }

    private void notifyIfNeeded(Context context, String requestId, String statusRaw, String messageRaw) {
        String status = normalizeStatus(statusRaw);
        String signature = requestId.trim() + "|" + status;
        String lastSignature = AppPrefs.getWifiChangeLastNotificationSignature(context);
        if (signature.equals(lastSignature)) return;

        if (!canPostNotifications(context)) return;

        NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager == null) return;
        ensureChannel(manager);

        String title;
        if ("succeeded".equals(status)) {
            title = "Wi-Fi atualizado com sucesso";
        } else if ("rejected".equals(status)) {
            title = "Solicitacao de Wi-Fi finalizada";
        } else {
            title = "Atualizacao da solicitacao de Wi-Fi";
        }

        String message = firstNonBlank(messageRaw);
        if (message.isEmpty()) {
            if ("succeeded".equals(status)) {
                message = "Sua solicitacao foi concluida. Toque para conferir no app.";
            } else {
                message = "Sua solicitacao foi finalizada. Toque para conferir os detalhes.";
            }
        }

        Intent openIntent = new Intent(context, MainActivity.class);
        openIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context,
                requestId.hashCode(),
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_fa_circle_check)
                .setContentTitle(title)
                .setContentText(message)
                .setStyle(new NotificationCompat.BigTextStyle().bigText(message))
                .setContentIntent(pendingIntent)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_HIGH);

        NotificationManagerCompat.from(context)
                .notify(NOTIFICATION_ID_BASE + Math.abs(requestId.hashCode() % 1000), builder.build());

        AppPrefs.setWifiChangeLastNotificationSignature(context, signature);
    }

    private static void ensureChannel(NotificationManager manager) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return;
        NotificationChannel existing = manager.getNotificationChannel(CHANNEL_ID);
        if (existing != null) return;

        NotificationChannel channel = new NotificationChannel(
                CHANNEL_ID,
                "Atualizacoes do Wi-Fi",
                NotificationManager.IMPORTANCE_HIGH
        );
        channel.setDescription("Notificacoes sobre conclusao da solicitacao de troca de Wi-Fi.");
        manager.createNotificationChannel(channel);
    }

    private static boolean canPostNotifications(Context context) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return true;
        return ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS)
                == PackageManager.PERMISSION_GRANTED;
    }
}

package com.example.vmaxnet;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;

import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;

public final class PushRegistrationHelper {
    private static final String TAG = "PushRegistration";

    private PushRegistrationHelper() {
    }

    public static void registerIfPossible(Context context, String authToken, String contrato) {
        if (context == null) return;
        String token = authToken == null ? "" : authToken.trim();
        String contract = contrato == null ? "" : contrato.trim();
        if (token.isEmpty() || contract.isEmpty()) return;

        if (!AppPrefs.isNotificationsEnabled(context)) return;

        try {
            if (FirebaseApp.getApps(context).isEmpty()) {
                FirebaseApp.initializeApp(context);
            }
            if (FirebaseApp.getApps(context).isEmpty()) {
                Log.w(TAG, "Firebase nao configurado. Registro push ignorado.");
                return;
            }
        } catch (Exception e) {
            Log.w(TAG, "Falha ao inicializar Firebase para push: " + e.getMessage());
            return;
        }

        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(task -> {
            if (!task.isSuccessful() || task.getResult() == null || task.getResult().trim().isEmpty()) {
                Log.w(TAG, "Token FCM indisponivel para registro.");
                return;
            }

            final String pushToken = task.getResult().trim();
            AppPrefs.setPushFcmToken(context, pushToken);

            new Thread(() -> {
                try {
                    ApiClient.ApiResponse response = ApiClient.registerPushToken(
                            token,
                            contract,
                            pushToken,
                            resolveDeviceId(context),
                            resolveAppVersion(context)
                    );
                    if (!response.isSuccessful()) {
                        Log.w(TAG, "Falha ao registrar push no backend: HTTP " + response.statusCode);
                    }
                } catch (Exception e) {
                    Log.w(TAG, "Erro ao registrar push no backend: " + e.getMessage());
                }
            }).start();
        });
    }

    public static void unregisterBestEffort(Context context, String authToken) {
        if (context == null) return;
        String token = authToken == null ? "" : authToken.trim();
        if (token.isEmpty()) return;

        final String pushToken = AppPrefs.getPushFcmToken(context).trim();
        if (pushToken.isEmpty()) return;

        new Thread(() -> {
            try {
                ApiClient.unregisterPushToken(token, pushToken);
            } catch (Exception e) {
                Log.w(TAG, "Erro ao remover push token no backend: " + e.getMessage());
            }
        }).start();
    }

    private static String resolveDeviceId(Context context) {
        try {
            String value = Settings.Secure.getString(context.getContentResolver(), Settings.Secure.ANDROID_ID);
            return value == null ? "" : value.trim();
        } catch (Exception ignored) {
            return "";
        }
    }

    private static String resolveAppVersion(Context context) {
        try {
            PackageInfo info = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            String version = info.versionName;
            return version == null ? "" : version.trim();
        } catch (Exception ignored) {
            return "";
        }
    }
}

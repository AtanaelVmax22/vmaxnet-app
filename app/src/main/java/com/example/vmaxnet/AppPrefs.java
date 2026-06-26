package com.example.vmaxnet;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKeys;

public final class AppPrefs {

    private static final String PREFS_NAME = "vmaxnet_prefs";
    private static final String KEY_ONBOARDING_DONE = "onboarding_done";
    private static final String KEY_AUTH_TOKEN = "auth_token";
    private static final String KEY_CPF_CNPJ = "cpf_cnpj";
    private static final String KEY_SELECTED_CONTRATO = "selected_contrato";
    private static final String KEY_DARK_MODE = "dark_mode";
    private static final String KEY_NOTIFICATIONS = "notifications";
    private static final String KEY_BACKGROUND_AUTH_TOKEN = "background_auth_token";
    private static final String KEY_REMEMBER_LOGIN = "remember_login";
    private static final String KEY_BIOMETRIC_ENABLED = "biometric_enabled";
    private static final String KEY_FINANCE_OPEN_SIGNATURE_SEEN = "finance_open_signature_seen";
    private static final String KEY_FINANCE_TAB_SEEN_ALL = "finance_tab_seen_all";
    private static final String KEY_FINANCE_TAB_SEEN_OPEN = "finance_tab_seen_open";
    private static final String KEY_FINANCE_TAB_SEEN_PAID = "finance_tab_seen_paid";
    private static final String KEY_FINANCE_TAB_SEEN_OVERDUE = "finance_tab_seen_overdue";
    private static final String KEY_PROMESSA_PAGAMENTO_USED_PREFIX = "promessa_pagamento_used_";
    private static final String KEY_WIFI_CHANGE_LAST_NOTIFICATION_SIGNATURE = "wifi_change_last_notification_signature";
    private static final String KEY_WIFI_CHANGE_WATCH_REQUEST_ID = "wifi_change_watch_request_id";
    private static final String KEY_WIFI_CHANGE_WATCH_CONTRATO = "wifi_change_watch_contrato";
    private static final String KEY_PUSH_FCM_TOKEN = "push_fcm_token";

    private AppPrefs() {
    }

    private static SharedPreferences prefsCache;

    private static synchronized SharedPreferences prefs(Context context) {
        if (prefsCache != null) return prefsCache;

        Context appContext = context.getApplicationContext();
        try {
            String masterKeyAlias = MasterKeys.getOrCreate(MasterKeys.AES256_GCM_SPEC);

            prefsCache = EncryptedSharedPreferences.create(
                    PREFS_NAME,
                    masterKeyAlias,
                    appContext,
                    EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                    EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            );
        } catch (Exception ignored) {
            prefsCache = appContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        }

        return prefsCache;
    }

    public static boolean isOnboardingDone(Context context) {
        return prefs(context).getBoolean(KEY_ONBOARDING_DONE, false);
    }

    public static void setOnboardingDone(Context context, boolean done) {
        prefs(context).edit().putBoolean(KEY_ONBOARDING_DONE, done).apply();
    }

    public static String getAuthToken(Context context) {
        return prefs(context).getString(KEY_AUTH_TOKEN, "");
    }

    public static void setAuthToken(Context context, String token) {
        prefs(context).edit().putString(KEY_AUTH_TOKEN, token == null ? "" : token).apply();
    }

    public static String getBackgroundAuthToken(Context context) {
        return prefs(context).getString(KEY_BACKGROUND_AUTH_TOKEN, "");
    }

    public static void setBackgroundAuthToken(Context context, String token) {
        prefs(context).edit().putString(KEY_BACKGROUND_AUTH_TOKEN, token == null ? "" : token).apply();
    }

    public static String getCpfCnpj(Context context) {
        return prefs(context).getString(KEY_CPF_CNPJ, "");
    }

    public static void setCpfCnpj(Context context, String cpfCnpj) {
        prefs(context).edit().putString(KEY_CPF_CNPJ, cpfCnpj == null ? "" : cpfCnpj).apply();
    }

    public static String getSelectedContrato(Context context) {
        return prefs(context).getString(KEY_SELECTED_CONTRATO, "");
    }

    public static void setSelectedContrato(Context context, String contrato) {
        prefs(context).edit().putString(KEY_SELECTED_CONTRATO, contrato == null ? "" : contrato).apply();
    }

    public static boolean isDarkModeEnabled(Context context) {
        return prefs(context).getBoolean(KEY_DARK_MODE, true);
    }

    public static void setDarkModeEnabled(Context context, boolean enabled) {
        prefs(context).edit().putBoolean(KEY_DARK_MODE, enabled).apply();
    }

    public static boolean isNotificationsEnabled(Context context) {
        return prefs(context).getBoolean(KEY_NOTIFICATIONS, true);
    }

    public static void setNotificationsEnabled(Context context, boolean enabled) {
        prefs(context).edit().putBoolean(KEY_NOTIFICATIONS, enabled).apply();
    }

    public static boolean isRememberLoginEnabled(Context context) {
        return prefs(context).getBoolean(KEY_REMEMBER_LOGIN, true);
    }

    public static void setRememberLoginEnabled(Context context, boolean enabled) {
        prefs(context).edit().putBoolean(KEY_REMEMBER_LOGIN, enabled).apply();
    }

    public static boolean isBiometricEnabled(Context context) {
        return prefs(context).getBoolean(KEY_BIOMETRIC_ENABLED, false);
    }

    public static void setBiometricEnabled(Context context, boolean enabled) {
        prefs(context).edit().putBoolean(KEY_BIOMETRIC_ENABLED, enabled).apply();
    }

    public static String getFinanceOpenSignatureSeen(Context context) {
        return prefs(context).getString(KEY_FINANCE_OPEN_SIGNATURE_SEEN, "");
    }

    public static void setFinanceOpenSignatureSeen(Context context, String signature) {
        prefs(context).edit().putString(KEY_FINANCE_OPEN_SIGNATURE_SEEN, signature == null ? "" : signature).apply();
    }

    public static String getFinanceTabSignatureSeen(Context context, String tabKey) {
        return prefs(context).getString(resolveFinanceTabSeenKey(tabKey), "");
    }

    public static void setFinanceTabSignatureSeen(Context context, String tabKey, String signature) {
        prefs(context).edit().putString(resolveFinanceTabSeenKey(tabKey), signature == null ? "" : signature).apply();
    }

    public static boolean isPromessaPagamentoUsed(Context context, String contrato) {
        String key = resolvePromessaPagamentoKey(contrato);
        if (key.isEmpty()) return false;
        return prefs(context).getBoolean(key, false);
    }

    public static void setPromessaPagamentoUsed(Context context, String contrato, boolean used) {
        String key = resolvePromessaPagamentoKey(contrato);
        if (key.isEmpty()) return;
        prefs(context).edit().putBoolean(key, used).apply();
    }

    public static String getWifiChangeLastNotificationSignature(Context context) {
        return prefs(context).getString(KEY_WIFI_CHANGE_LAST_NOTIFICATION_SIGNATURE, "");
    }

    public static void setWifiChangeLastNotificationSignature(Context context, String signature) {
        prefs(context).edit().putString(KEY_WIFI_CHANGE_LAST_NOTIFICATION_SIGNATURE, signature == null ? "" : signature).apply();
    }

    public static void clearWifiChangeLastNotificationSignature(Context context) {
        prefs(context).edit().remove(KEY_WIFI_CHANGE_LAST_NOTIFICATION_SIGNATURE).apply();
    }

    public static String getWifiChangeWatchRequestId(Context context) {
        return prefs(context).getString(KEY_WIFI_CHANGE_WATCH_REQUEST_ID, "");
    }

    public static String getWifiChangeWatchContrato(Context context) {
        return prefs(context).getString(KEY_WIFI_CHANGE_WATCH_CONTRATO, "");
    }

    public static void setWifiChangeWatchState(Context context, String requestId, String contrato) {
        prefs(context).edit()
                .putString(KEY_WIFI_CHANGE_WATCH_REQUEST_ID, requestId == null ? "" : requestId.trim())
                .putString(KEY_WIFI_CHANGE_WATCH_CONTRATO, contrato == null ? "" : contrato.trim())
                .apply();
    }

    public static void clearWifiChangeWatchState(Context context) {
        prefs(context).edit()
                .remove(KEY_WIFI_CHANGE_WATCH_REQUEST_ID)
                .remove(KEY_WIFI_CHANGE_WATCH_CONTRATO)
                .apply();
    }

    public static String getPushFcmToken(Context context) {
        return prefs(context).getString(KEY_PUSH_FCM_TOKEN, "");
    }

    public static void setPushFcmToken(Context context, String token) {
        prefs(context).edit().putString(KEY_PUSH_FCM_TOKEN, token == null ? "" : token.trim()).apply();
    }

    private static String resolveFinanceTabSeenKey(String tabKey) {
        if ("all".equals(tabKey)) return KEY_FINANCE_TAB_SEEN_ALL;
        if ("open".equals(tabKey)) return KEY_FINANCE_TAB_SEEN_OPEN;
        if ("paid".equals(tabKey)) return KEY_FINANCE_TAB_SEEN_PAID;
        if ("overdue".equals(tabKey)) return KEY_FINANCE_TAB_SEEN_OVERDUE;
        return KEY_FINANCE_TAB_SEEN_ALL;
    }

    private static String resolvePromessaPagamentoKey(String contrato) {
        String value = contrato == null ? "" : contrato.trim();
        if (value.isEmpty()) return "";
        return KEY_PROMESSA_PAGAMENTO_USED_PREFIX + value;
    }

    public static void clearSession(Context context) {
        prefs(context).edit()
                .remove(KEY_AUTH_TOKEN)
                .remove(KEY_BACKGROUND_AUTH_TOKEN)
                .remove(KEY_CPF_CNPJ)
                .remove(KEY_SELECTED_CONTRATO)
                .remove(KEY_FINANCE_OPEN_SIGNATURE_SEEN)
                .remove(KEY_FINANCE_TAB_SEEN_ALL)
                .remove(KEY_FINANCE_TAB_SEEN_OPEN)
                .remove(KEY_FINANCE_TAB_SEEN_PAID)
                .remove(KEY_FINANCE_TAB_SEEN_OVERDUE)
                .remove(KEY_WIFI_CHANGE_LAST_NOTIFICATION_SIGNATURE)
                .remove(KEY_WIFI_CHANGE_WATCH_REQUEST_ID)
                .remove(KEY_WIFI_CHANGE_WATCH_CONTRATO)
                .apply();
    }
}

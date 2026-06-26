package com.example.vmaxnet;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class WifiChangeBootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) return;

        String action = intent.getAction();
        if (action == null) return;

        boolean allowedAction = Intent.ACTION_BOOT_COMPLETED.equals(action)
                || Intent.ACTION_MY_PACKAGE_REPLACED.equals(action);
        if (!allowedAction) return;

        if (!AppPrefs.isNotificationsEnabled(context)) return;

        String requestId = AppPrefs.getWifiChangeWatchRequestId(context);
        String contrato = AppPrefs.getWifiChangeWatchContrato(context);
        if ((requestId == null || requestId.trim().isEmpty())
                && (contrato == null || contrato.trim().isEmpty())) {
            return;
        }

        WifiChangeStatusWorker.enqueue(context, requestId, contrato, 20L);
    }
}

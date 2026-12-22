package com.example.childapp.services;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;

public class ThreatMonitorService extends NotificationListenerService {
    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        if (sbn == null) return;
        Log.d("ThreatMonitor", "Notification from: " + sbn.getPackageName());
    }
}

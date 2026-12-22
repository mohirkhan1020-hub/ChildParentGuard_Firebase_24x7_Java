package com.example.childapp.services;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.BatteryManager;
import android.os.Build;
import android.os.IBinder;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import com.example.childapp.activities.BlockScreenActivity;
import com.example.childapp.activities.UrgentRingActivity;
import com.example.childapp.helpers.FirebaseConfigManager;
import com.example.childapp.receivers.HeartbeatAlarmReceiver;
import com.example.childapp.workers.KeepAliveWorker;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class FirebaseCommandService extends Service {
    private static final String CH_ID = "child_guard_sync";
    private DatabaseReference cmdRef;
    private ChildEventListener cmdListener;
    private DatabaseReference connectedRef;
    private ValueEventListener connectedListener;

    @Override
    public void onCreate() {
        super.onCreate();
        startAsForeground();
        scheduleHeartbeatAlarm(this);
        scheduleKeepAliveWorker(this);
        attachFirebaseListeners();
    }

    private void startAsForeground() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel ch = new NotificationChannel(
                    CH_ID, "Child Guard 24/7 Protection", NotificationManager.IMPORTANCE_LOW);
            NotificationManager nm = getSystemService(NotificationManager.class);
            if (nm != null) nm.createNotificationChannel(ch);
        }
        Notification n = new NotificationCompat.Builder(this, CH_ID)
                .setContentTitle("Child Guard Active")
                .setContentText("Connected 24/7 with Parent Guard")
                .setSmallIcon(android.R.drawable.ic_lock_lock)
                .setOngoing(true)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .build();
        startForeground(101, n);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        sendHeartbeatPing();
        if (cmdRef == null) attachFirebaseListeners();
        return START_STICKY;
    }

    private void attachFirebaseListeners() {
        DatabaseReference root = FirebaseConfigManager.getRootRef(this);
        if (root == null) return;
        String deviceId = FirebaseConfigManager.getDeviceId(this);

        // Real-time online/offline presence via .info/connected
        connectedRef = root.getDatabase().getReference(".info/connected");
        DatabaseReference statusRef = root.child("devices").child(deviceId).child("status");
        connectedListener = new ValueEventListener() {
            @Override public void onDataChange(@NonNull DataSnapshot snapshot) {
                Boolean connected = snapshot.getValue(Boolean.class);
                if (Boolean.TRUE.equals(connected)) {
                    Map<String, Object> offline = new HashMap<>();
                    offline.put("online", false);
                    offline.put("lastSeen", System.currentTimeMillis());
                    statusRef.onDisconnect().updateChildren(offline);
                    sendHeartbeatPing();
                }
            }
            @Override public void onCancelled(@NonNull DatabaseError error) {}
        };
        connectedRef.addValueEventListener(connectedListener);

        // Real-time command listener
        cmdRef = root.child("devices").child(deviceId).child("commands");
        cmdListener = new ChildEventListener() {
            @Override public void onChildAdded(@NonNull DataSnapshot snap, String prev) {
                Boolean executed = snap.child("executed").getValue(Boolean.class);
                if (Boolean.TRUE.equals(executed)) return;

                String type = snap.child("type").getValue(String.class);
                if (type != null) handleCommand(type);
                snap.getRef().child("executed").setValue(true);
            }
            @Override public void onChildChanged(@NonNull DataSnapshot snap, String prev) {}
            @Override public void onChildRemoved(@NonNull DataSnapshot snap) {}
            @Override public void onChildMoved(@NonNull DataSnapshot snap, String prev) {}
            @Override public void onCancelled(@NonNull DatabaseError error) {}
        };
        cmdRef.addChildEventListener(cmdListener);
    }

    private void handleCommand(String type) {
        if ("LOCK_DEVICE".equals(type)) {
            Intent i = new Intent(this, BlockScreenActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            i.putExtra("reason", "admin_lock");
            startActivity(i);
        } else if ("URGENT_RING".equals(type)) {
            Intent i = new Intent(this, UrgentRingActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(i);
        } else if ("REQUEST_LOCATION".equals(type)) {
            sendHeartbeatPing();
        }
    }

    private void sendHeartbeatPing() {
        DatabaseReference root = FirebaseConfigManager.getRootRef(this);
        if (root == null) return;
        String deviceId = FirebaseConfigManager.getDeviceId(this);
        BatteryManager bm = (BatteryManager) getSystemService(BATTERY_SERVICE);
        int level = bm != null ? bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY) : -1;

        Map<String, Object> status = new HashMap<>();
        status.put("online", true);
        status.put("battery", level);
        status.put("lastSeen", System.currentTimeMillis());
        root.child("devices").child(deviceId).child("status").updateChildren(status);
    }

    public static void scheduleHeartbeatAlarm(Context ctx) {
        AlarmManager am = (AlarmManager) ctx.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;
        Intent i = new Intent(ctx, HeartbeatAlarmReceiver.class);
        PendingIntent pi = PendingIntent.getBroadcast(
                ctx, 2001, i, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        long interval = 3 * 60 * 1000L; // 3 minutes
        am.setInexactRepeating(AlarmManager.ELAPSED_REALTIME_WAKEUP,
                SystemClock.elapsedRealtime() + interval, interval, pi);
    }

    public static void scheduleKeepAliveWorker(Context ctx) {
        PeriodicWorkRequest req = new PeriodicWorkRequest.Builder(KeepAliveWorker.class, 15, TimeUnit.MINUTES)
                .build();
        WorkManager.getInstance(ctx).enqueueUniquePeriodicWork(
                "cg_keep_alive", ExistingPeriodicWorkPolicy.KEEP, req);
    }

    @Override
    public void onTaskRemoved(Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        scheduleHeartbeatAlarm(this);
        Intent restart = new Intent(getApplicationContext(), FirebaseCommandService.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(restart);
        } else {
            startService(restart);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (cmdRef != null && cmdListener != null) cmdRef.removeEventListener(cmdListener);
        if (connectedRef != null && connectedListener != null) connectedRef.removeEventListener(connectedListener);
        scheduleHeartbeatAlarm(this);
    }

    @Override public IBinder onBind(Intent intent) { return null; }
}

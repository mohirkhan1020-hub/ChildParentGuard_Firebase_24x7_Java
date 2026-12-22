package com.example.childapp.helpers;

import android.content.Context;
import android.text.TextUtils;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class FirebaseConfigManager {
    private static final String PREF = "cg_firebase_cfg";
    private static final String KEY_DB_URL = "db_url";
    private static final String KEY_API_KEY = "api_key";
    private static final String KEY_PROJECT_ID = "project_id";
    private static final String KEY_APP_ID = "app_id";
    private static final String KEY_DEVICE_ID = "device_id";
    private static final String CUSTOM_APP_NAME = "ChildGuardCustom";

    public static void saveConfig(Context ctx, String dbUrl, String apiKey, String projectId, String appId, String deviceId) {
        ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit()
                .putString(KEY_DB_URL, dbUrl.trim())
                .putString(KEY_API_KEY, apiKey.trim())
                .putString(KEY_PROJECT_ID, projectId.trim())
                .putString(KEY_APP_ID, appId.trim())
                .putString(KEY_DEVICE_ID, deviceId.trim())
                .apply();
    }

    public static String getDbUrl(Context ctx) {
        return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY_DB_URL, "");
    }
    public static String getApiKey(Context ctx) {
        return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY_API_KEY, "");
    }
    public static String getProjectId(Context ctx) {
        return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY_PROJECT_ID, "");
    }
    public static String getAppId(Context ctx) {
        return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY_APP_ID, "");
    }
    public static String getDeviceId(Context ctx) {
        return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY_DEVICE_ID, "child_001");
    }

    public static boolean isConfigured(Context ctx) {
        return !TextUtils.isEmpty(getDbUrl(ctx))
                && !TextUtils.isEmpty(getApiKey(ctx))
                && !TextUtils.isEmpty(getProjectId(ctx))
                && !TextUtils.isEmpty(getAppId(ctx));
    }

    public static synchronized FirebaseDatabase getDatabase(Context ctx) {
        if (!isConfigured(ctx)) return null;
        try {
            FirebaseApp existing = null;
            for (FirebaseApp app : FirebaseApp.getApps(ctx)) {
                if (CUSTOM_APP_NAME.equals(app.getName())) {
                    existing = app;
                    break;
                }
            }
            if (existing == null) {
                FirebaseOptions options = new FirebaseOptions.Builder()
                        .setDatabaseUrl(getDbUrl(ctx))
                        .setApiKey(getApiKey(ctx))
                        .setProjectId(getProjectId(ctx))
                        .setApplicationId(getAppId(ctx))
                        .build();
                existing = FirebaseApp.initializeApp(ctx.getApplicationContext(), options, CUSTOM_APP_NAME);
            }
            return FirebaseDatabase.getInstance(existing, getDbUrl(ctx));
        } catch (Exception e) {
            return null;
        }
    }

    public static DatabaseReference getRootRef(Context ctx) {
        FirebaseDatabase db = getDatabase(ctx);
        return db != null ? db.getReference() : null;
    }
}

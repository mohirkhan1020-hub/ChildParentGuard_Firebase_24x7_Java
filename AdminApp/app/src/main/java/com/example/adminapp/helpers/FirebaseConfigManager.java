package com.example.adminapp.helpers;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class FirebaseConfigManager {
    private static final String PREF = "pg_firebase_cfg";
    private static final String KEY_DB_URL = "db_url";
    private static final String KEY_API_KEY = "api_key";
    private static final String KEY_PROJECT_ID = "project_id";
    private static final String KEY_APP_ID = "app_id";
    private static final String KEY_CHILD_ID = "active_child_id";
    private static final String CUSTOM_APP_NAME = "ParentGuardCustom";

    public static void saveConfig(Context ctx, String dbUrl, String apiKey, String projectId, String appId) {
        ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit()
                .putString(KEY_DB_URL, dbUrl.trim())
                .putString(KEY_API_KEY, apiKey.trim())
                .putString(KEY_PROJECT_ID, projectId.trim())
                .putString(KEY_APP_ID, appId.trim())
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
    public static void setActiveChildId(Context ctx, String childId) {
        ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().putString(KEY_CHILD_ID, childId.trim()).apply();
    }
    public static String getActiveChildId(Context ctx) {
        return ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY_CHILD_ID, "child_001");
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
            FirebaseDatabase db = FirebaseDatabase.getInstance(existing, getDbUrl(ctx));
            return db;
        } catch (Exception e) {
            return null;
        }
    }

    public static DatabaseReference getRootRef(Context ctx) {
        FirebaseDatabase db = getDatabase(ctx);
        return db != null ? db.getReference() : null;
    }

    public static void resetApp(Context ctx) {
        for (FirebaseApp app : FirebaseApp.getApps(ctx)) {
            if (CUSTOM_APP_NAME.equals(app.getName())) {
                app.delete();
                break;
            }
        }
    }
}

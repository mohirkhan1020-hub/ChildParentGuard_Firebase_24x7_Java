package com.example.childapp.helpers;
import android.content.Context;
public class ShortsQuotaHelper {
    public static boolean isBlocked(Context ctx) {
        return ctx.getSharedPreferences("cg_prefs", Context.MODE_PRIVATE).getBoolean("shorts_blocked", false);
    }
}

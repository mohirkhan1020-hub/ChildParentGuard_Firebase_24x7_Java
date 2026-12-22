package com.example.childapp.services;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.view.accessibility.AccessibilityEvent;
import com.example.childapp.activities.BlockScreenActivity;
import com.example.childapp.helpers.ShortsQuotaHelper;

public class AppBlockService extends AccessibilityService {
    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null || event.getPackageName() == null) return;
        String pkg = event.getPackageName().toString();
        if (pkg.equals("com.zhiliaoapp.musically") && ShortsQuotaHelper.isBlocked(this)) {
            Intent i = new Intent(this, BlockScreenActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
            i.putExtra("reason", "shorts");
            startActivity(i);
        }
    }
    @Override public void onInterrupt() {}
}

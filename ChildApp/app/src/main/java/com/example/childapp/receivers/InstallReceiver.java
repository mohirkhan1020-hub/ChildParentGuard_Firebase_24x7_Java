package com.example.childapp.receivers;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
public class InstallReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context ctx, Intent i) {
        if (i.getData() != null) Log.d("InstallReceiver", "New package: " + i.getData().getSchemeSpecificPart());
    }
}

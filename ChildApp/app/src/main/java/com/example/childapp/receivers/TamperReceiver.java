package com.example.childapp.receivers;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
public class TamperReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context ctx, Intent i) {
        Log.d("TamperReceiver", "Action: " + i.getAction());
    }
}

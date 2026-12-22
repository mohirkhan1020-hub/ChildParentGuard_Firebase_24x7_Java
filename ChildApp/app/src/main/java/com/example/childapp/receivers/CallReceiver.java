package com.example.childapp.receivers;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
public class CallReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context ctx, Intent i) {
        Log.d("CallReceiver", "Phone state changed");
    }
}

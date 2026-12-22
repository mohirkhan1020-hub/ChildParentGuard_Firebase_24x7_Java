package com.example.childapp.workers;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.example.childapp.services.FirebaseCommandService;

public class KeepAliveWorker extends Worker {
    public KeepAliveWorker(@NonNull Context ctx, @NonNull WorkerParameters params) {
        super(ctx, params);
    }

    @NonNull @Override
    public Result doWork() {
        ContextCompat.startForegroundService(getApplicationContext(),
                new Intent(getApplicationContext(), FirebaseCommandService.class));
        return Result.success();
    }
}

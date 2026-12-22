package com.example.childapp.workers;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
public class TimeLimitWorker extends Worker {
    public TimeLimitWorker(@NonNull Context ctx, @NonNull WorkerParameters params) { super(ctx, params); }
    @NonNull @Override public Result doWork() { return Result.success(); }
}

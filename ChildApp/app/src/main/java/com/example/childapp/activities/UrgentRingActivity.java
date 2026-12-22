package com.example.childapp.activities;

import android.os.Bundle;
import android.view.WindowManager;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.childapp.R;

public class UrgentRingActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        setContentView(R.layout.activity_urgent_ring);

        Button btnStop = findViewById(R.id.btnStopRing);
        btnStop.setOnClickListener(v -> finish());
    }
}

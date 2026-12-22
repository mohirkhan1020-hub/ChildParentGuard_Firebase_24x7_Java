package com.example.childapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.childapp.R;

public class PermissionsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_permissions);

        Button btnAcc = findViewById(R.id.btnGrantAccessibility);
        Button btnUsage = findViewById(R.id.btnGrantUsage);
        Button btnOverlay = findViewById(R.id.btnGrantOverlay);
        Button btnContinue = findViewById(R.id.btnContinueToLink);

        btnAcc.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        btnUsage.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)));
        btnOverlay.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION)));
        btnContinue.setOnClickListener(v -> {
            startActivity(new Intent(this, LinkDeviceActivity.class));
            finish();
        });
    }
}

package com.example.childapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.example.childapp.R;
import com.example.childapp.services.FirebaseCommandService;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class DashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        ContextCompat.startForegroundService(this, new Intent(this, FirebaseCommandService.class));

        TextView tvStatus = findViewById(R.id.tvProtectionStatus);
        SwitchMaterial swProtect = findViewById(R.id.swProtection);
        Button btnSos = findViewById(R.id.btnSos);
        Button btnBlockPreview = findViewById(R.id.btnPreviewBlock);

        swProtect.setOnCheckedChangeListener((buttonView, isChecked) ->
            tvStatus.setText(isChecked ? "সুরক্ষিত / Protected" : "অরক্ষিত / Unprotected")
        );

        btnSos.setOnClickListener(v ->
            Toast.makeText(this, "SOS Alert & 10s Audio triggered!", Toast.LENGTH_LONG).show()
        );

        btnBlockPreview.setOnClickListener(v -> {
            Intent i = new Intent(this, BlockScreenActivity.class);
            i.putExtra("reason", "app");
            startActivity(i);
        });
    }
}

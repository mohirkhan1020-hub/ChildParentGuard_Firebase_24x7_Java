package com.example.adminapp.activities;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.adminapp.R;
import com.example.adminapp.helpers.FirebaseConfigManager;
import com.google.firebase.database.DatabaseReference;

public class SettingsActivity extends AppCompatActivity {
    private EditText etDbUrl, etApiKey, etProjectId, etAppId, etChildId;
    private TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        tvStatus = findViewById(R.id.tvFbStatus);
        etDbUrl = findViewById(R.id.etFbDbUrl);
        etApiKey = findViewById(R.id.etFbApiKey);
        etProjectId = findViewById(R.id.etFbProjectId);
        etAppId = findViewById(R.id.etFbAppId);
        etChildId = findViewById(R.id.etActiveChildId);

        etDbUrl.setText(FirebaseConfigManager.getDbUrl(this));
        etApiKey.setText(FirebaseConfigManager.getApiKey(this));
        etProjectId.setText(FirebaseConfigManager.getProjectId(this));
        etAppId.setText(FirebaseConfigManager.getAppId(this));
        etChildId.setText(FirebaseConfigManager.getActiveChildId(this));

        updateStatusText();

        Button btnSave = findViewById(R.id.btnSaveFirebase);
        Button btnTest = findViewById(R.id.btnTestFirebase);
        Button btnLogout = findViewById(R.id.btnLogoutSettings);

        btnSave.setOnClickListener(v -> {
            String dbUrl = etDbUrl.getText().toString().trim();
            String apiKey = etApiKey.getText().toString().trim();
            String projectId = etProjectId.getText().toString().trim();
            String appId = etAppId.getText().toString().trim();
            String childId = etChildId.getText().toString().trim();

            if (dbUrl.isEmpty() || apiKey.isEmpty() || projectId.isEmpty() || appId.isEmpty()) {
                Toast.makeText(this, "Please fill all 4 Firebase fields", Toast.LENGTH_SHORT).show();
                return;
            }
            FirebaseConfigManager.resetApp(this);
            FirebaseConfigManager.saveConfig(this, dbUrl, apiKey, projectId, appId);
            if (!childId.isEmpty()) FirebaseConfigManager.setActiveChildId(this, childId);

            DatabaseReference ref = FirebaseConfigManager.getRootRef(this);
            if (ref != null) {
                ref.child("admin_status").child("last_connected").setValue(System.currentTimeMillis());
                Toast.makeText(this, "Firebase Saved & Initialized!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Invalid Firebase credentials", Toast.LENGTH_LONG).show();
            }
            updateStatusText();
        });

        btnTest.setOnClickListener(v -> {
            DatabaseReference ref = FirebaseConfigManager.getRootRef(this);
            if (ref == null) {
                Toast.makeText(this, "Configure Firebase first!", Toast.LENGTH_SHORT).show();
                return;
            }
            long now = System.currentTimeMillis();
            ref.child("connection_test").child("admin_ping").setValue(now)
                .addOnSuccessListener(unused -> {
                    tvStatus.setText("Status: Connected (Ping OK)");
                    tvStatus.setTextColor(Color.parseColor("#10B981"));
                    Toast.makeText(this, "Firebase Connected Successfully!", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    tvStatus.setText("Status: Failed — " + e.getMessage());
                    tvStatus.setTextColor(Color.parseColor("#EF4444"));
                    Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
        });

        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finishAffinity();
        });
    }

    private void updateStatusText() {
        if (FirebaseConfigManager.isConfigured(this)) {
            tvStatus.setText("Status: Configured (Ready to Test)");
            tvStatus.setTextColor(Color.parseColor("#2563EB"));
        } else {
            tvStatus.setText("Status: Not Configured");
            tvStatus.setTextColor(Color.parseColor("#EF4444"));
        }
    }
}

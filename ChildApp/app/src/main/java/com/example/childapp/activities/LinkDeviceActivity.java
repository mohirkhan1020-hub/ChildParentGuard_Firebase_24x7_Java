package com.example.childapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.childapp.R;

public class LinkDeviceActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_link_device);

        EditText etCode = findViewById(R.id.etPairCode);
        Button btnLink = findViewById(R.id.btnVerifyLink);

        btnLink.setOnClickListener(v -> {
            String code = etCode.getText().toString().trim();
            if (code.length() == 6) {
                getSharedPreferences("cg_prefs", MODE_PRIVATE).edit().putString("pair_code", code).apply();
                Toast.makeText(this, "Device Linked!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, DashboardActivity.class));
                finish();
            } else {
                Toast.makeText(this, "Enter valid 6-digit code", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

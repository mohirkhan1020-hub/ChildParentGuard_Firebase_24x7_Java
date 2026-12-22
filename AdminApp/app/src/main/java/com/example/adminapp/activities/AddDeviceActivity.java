package com.example.adminapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.adminapp.R;
import java.util.Random;

public class AddDeviceActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_device);

        TextView tvCode = findViewById(R.id.tvLinkCode);
        Button btnRegen = findViewById(R.id.btnRegenerate);
        Button btnOpenDash = findViewById(R.id.btnDonePairing);

        btnRegen.setOnClickListener(v -> {
            String code = String.valueOf(100000 + new Random().nextInt(900000));
            tvCode.setText(code);
            Toast.makeText(this, "New pairing code generated", Toast.LENGTH_SHORT).show();
        });

        btnOpenDash.setOnClickListener(v -> {
            startActivity(new Intent(this, DashboardActivity.class));
            finish();
        });
    }
}

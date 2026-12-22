package com.example.adminapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.adminapp.R;

public class DeviceListActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_device_list);

        View cardDevice = findViewById(R.id.cardChildDevice);
        Button btnAdd = findViewById(R.id.btnAddDevice);

        cardDevice.setOnClickListener(v -> startActivity(new Intent(this, DashboardActivity.class)));
        btnAdd.setOnClickListener(v -> startActivity(new Intent(this, AddDeviceActivity.class)));
    }
}

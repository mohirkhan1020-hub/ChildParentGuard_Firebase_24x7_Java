package com.example.adminapp.activities;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.adminapp.R;

public class SecurityControlActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feature_placeholder);
        TextView tv = findViewById(R.id.tvFeatureTitle);
        tv.setText("Security Control (13 Anti-Bypass Guards)");
    }
}

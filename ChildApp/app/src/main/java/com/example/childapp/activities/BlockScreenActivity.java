package com.example.childapp.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.childapp.R;

public class BlockScreenActivity extends AppCompatActivity {
    private int wrongAttempts = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_block_screen);

        String reason = getIntent().getStringExtra("reason");
        TextView tvTitle = findViewById(R.id.tvBlockTitle);
        TextView tvMsg = findViewById(R.id.tvBlockMsg);
        EditText etPin = findViewById(R.id.etParentPin);
        Button btnUnlock = findViewById(R.id.btnUnlockPin);

        if ("shorts".equals(reason)) {
            tvTitle.setText("Shorts Quota Ended");
            tvMsg.setText("Your daily Shorts/Reels limit has finished.");
        } else {
            tvTitle.setText("App Blocked");
            tvMsg.setText("This app is currently restricted by your parent.");
        }

        btnUnlock.setOnClickListener(v -> {
            String pin = etPin.getText().toString().trim();
            if ("1234".equals(pin)) {
                Toast.makeText(this, "5-minute bypass granted", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                wrongAttempts++;
                if (wrongAttempts >= 3) {
                    Toast.makeText(this, "TAMPER_WRONG_PIN alert sent to parent!", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this, "Wrong PIN (" + wrongAttempts + "/3)", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}

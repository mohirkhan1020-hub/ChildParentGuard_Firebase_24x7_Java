package com.example.childapp.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.example.childapp.R;
import com.example.childapp.adapters.OnboardingAdapter;

public class OnboardingActivity extends AppCompatActivity {
    private ViewPager2 vp;
    private Button btnNext, btnSkip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        vp = findViewById(R.id.viewPager);
        btnNext = findViewById(R.id.btnNext);
        btnSkip = findViewById(R.id.btnSkip);

        String[] titles = {
            "Welcome & Protection",
            "Smart Limits & Study Bonus",
            "Location & SOS Safety",
            "Setup & Auto-Restore"
        };
        String[] titlesBn = {
            "স্বাগতম ও পূর্ণাঙ্গ সুরক্ষা",
            "স্মার্ট লিমিট ও স্টাডি বোনাস",
            "লাইভ লোকেশন ও SOS নিরাপত্তা",
            "সেটআপ ও অটো-রিস্টোর"
        };
        String[] descs = {
            "Smart parental protection balancing study and screen time.",
            "Earn +50% bonus screen time with educational apps & chores.",
            "Real-time GPS check-ins and one-tap 10-second SOS alerts.",
            "Grant permissions once and link via 6-digit code."
        };

        vp.setAdapter(new OnboardingAdapter(titles, titlesBn, descs));

        btnSkip.setOnClickListener(v -> goNextScreen());
        btnNext.setOnClickListener(v -> {
            if (vp.getCurrentItem() < 3) vp.setCurrentItem(vp.getCurrentItem() + 1);
            else goNextScreen();
        });
    }

    private void goNextScreen() {
        startActivity(new Intent(this, PermissionsActivity.class));
        finish();
    }
}

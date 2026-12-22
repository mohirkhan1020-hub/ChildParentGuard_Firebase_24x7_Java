package com.example.adminapp.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.adminapp.R;

public class AlertsFragment extends Fragment {
    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_simple, container, false);
        TextView tv = v.findViewById(R.id.tvSimpleTitle);
        tv.setText("Real-Time Alerts\n• SOS Audio Recorded\n• New App Auto-Locked\n• Entered Safe Zone");
        return v;
    }
}

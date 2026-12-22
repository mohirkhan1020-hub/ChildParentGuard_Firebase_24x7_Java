package com.example.adminapp.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.adminapp.R;
import com.example.adminapp.activities.ChoreManagerActivity;
import com.example.adminapp.activities.LocationMapActivity;
import com.example.adminapp.activities.OneWayAudioActivity;
import com.example.adminapp.activities.RemoteCameraActivity;
import com.example.adminapp.activities.ScreenMirrorActivity;
import com.example.adminapp.helpers.FirebaseConfigManager;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.ValueEventListener;
import java.util.HashMap;
import java.util.Map;

public class HomeFragment extends Fragment {
    private boolean isFrozen = false;
    private TextView tvLiveStatus;
    private ValueEventListener statusListener;
    private DatabaseReference childStatusRef;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_home, container, false);

        Button btnFreeze = v.findViewById(R.id.btnInstantFreeze);
        Button btnMap = v.findViewById(R.id.btnOpenMap);
        Button btnCam = v.findViewById(R.id.btnOpenCam);
        Button btnMirror = v.findViewById(R.id.btnOpenMirror);
        Button btnAudio = v.findViewById(R.id.btnOpenAudio);
        Button btnChores = v.findViewById(R.id.btnOpenChores);
        tvLiveStatus = v.findViewById(R.id.tvLiveChildStatus);

        btnFreeze.setOnClickListener(view -> {
            isFrozen = !isFrozen;
            String cmdType = isFrozen ? "LOCK_DEVICE" : "UNLOCK_DEVICE";
            sendCommand(cmdType, isFrozen ? "Locked by Parent Guard" : "Unlocked");
            btnFreeze.setText(isFrozen ? "Unfreeze Phone (Unlock)" : "Instant Block (Freeze Phone)");
        });

        btnMap.setOnClickListener(view -> {
            sendCommand("REQUEST_LOCATION", "gps");
            startActivity(new Intent(getContext(), LocationMapActivity.class));
        });
        btnCam.setOnClickListener(view -> startActivity(new Intent(getContext(), RemoteCameraActivity.class)));
        btnMirror.setOnClickListener(view -> startActivity(new Intent(getContext(), ScreenMirrorActivity.class)));
        btnAudio.setOnClickListener(view -> {
            sendCommand("URGENT_RING", "alarm");
            startActivity(new Intent(getContext(), OneWayAudioActivity.class));
        });
        btnChores.setOnClickListener(view -> startActivity(new Intent(getContext(), ChoreManagerActivity.class)));

        listenChildStatus();
        return v;
    }

    private void sendCommand(String type, String payload) {
        if (getContext() == null) return;
        DatabaseReference root = FirebaseConfigManager.getRootRef(getContext());
        if (root == null) {
            Toast.makeText(getContext(), "Go to Settings & connect Firebase first!", Toast.LENGTH_LONG).show();
            return;
        }
        String childId = FirebaseConfigManager.getActiveChildId(getContext());
        String cmdId = root.child("devices").child(childId).child("commands").push().getKey();
        if (cmdId == null) cmdId = String.valueOf(System.currentTimeMillis());

        Map<String, Object> cmd = new HashMap<>();
        cmd.put("id", cmdId);
        cmd.put("type", type);
        cmd.put("payload", payload);
        cmd.put("timestamp", System.currentTimeMillis());
        cmd.put("executed", false);

        root.child("devices").child(childId).child("commands").child(cmdId).setValue(cmd)
                .addOnSuccessListener(unused -> Toast.makeText(getContext(), "Sent: " + type, Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(getContext(), "Send failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void listenChildStatus() {
        if (getContext() == null) return;
        DatabaseReference root = FirebaseConfigManager.getRootRef(getContext());
        if (root == null) {
            tvLiveStatus.setText("Firebase not connected (Open Settings)");
            return;
        }
        String childId = FirebaseConfigManager.getActiveChildId(getContext());
        childStatusRef = root.child("devices").child(childId).child("status");
        statusListener = new ValueEventListener() {
            @Override public void onDataChange(@NonNull DataSnapshot snap) {
                Boolean online = snap.child("online").getValue(Boolean.class);
                Long bat = snap.child("battery").getValue(Long.class);
                String text = "Child (" + childId + "): " + (Boolean.TRUE.equals(online) ? "ONLINE" : "OFFLINE")
                        + " • Battery: " + (bat != null ? bat + "%" : "--");
                tvLiveStatus.setText(text);
            }
            @Override public void onCancelled(@NonNull DatabaseError error) {}
        };
        childStatusRef.addValueEventListener(statusListener);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (childStatusRef != null && statusListener != null) {
            childStatusRef.removeEventListener(statusListener);
        }
    }
}

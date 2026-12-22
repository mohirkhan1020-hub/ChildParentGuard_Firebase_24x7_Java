package com.example.childapp.models;

public class WifiHistoryItem {
    public String ssid;
    public String bssid;
    public long timestamp;

    public WifiHistoryItem() {}
    public WifiHistoryItem(String ssid, String bssid, long timestamp) {
        this.ssid = ssid;
        this.bssid = bssid;
        this.timestamp = timestamp;
    }
}

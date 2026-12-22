package com.example.childapp.models;

public class KeylogItem {
    public String appPackage;
    public String text;
    public long timestamp;

    public KeylogItem() {}
    public KeylogItem(String appPackage, String text, long timestamp) {
        this.appPackage = appPackage;
        this.text = text;
        this.timestamp = timestamp;
    }
}

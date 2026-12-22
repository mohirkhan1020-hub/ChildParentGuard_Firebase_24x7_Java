package com.example.childapp.models;

public class ClipboardItem {
    public String content;
    public long timestamp;

    public ClipboardItem() {}
    public ClipboardItem(String content, long timestamp) {
        this.content = content;
        this.timestamp = timestamp;
    }
}

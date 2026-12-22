package com.example.childapp.models;

public class Command {
    public String id;
    public String type;
    public String payload;
    public long timestamp;
    public boolean executed;

    public Command() {}
    public Command(String id, String type, String payload, long timestamp) {
        this.id = id;
        this.type = type;
        this.payload = payload;
        this.timestamp = timestamp;
        this.executed = false;
    }
}

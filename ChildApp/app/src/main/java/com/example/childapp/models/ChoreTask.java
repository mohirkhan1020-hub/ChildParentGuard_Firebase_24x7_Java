package com.example.childapp.models;

public class ChoreTask {
    public String id;
    public String title;
    public int bonusMinutes;
    public String status; // pending, submitted, approved

    public ChoreTask() {}
    public ChoreTask(String id, String title, int bonusMinutes, String status) {
        this.id = id;
        this.title = title;
        this.bonusMinutes = bonusMinutes;
        this.status = status;
    }
}

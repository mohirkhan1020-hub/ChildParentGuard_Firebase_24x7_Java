package com.example.childapp.models;

public class AppUsage {
    public String packageName;
    public String appName;
    public long usedMillis;
    public long limitMillis;
    public boolean blocked;
    public boolean studyBonus;

    public AppUsage() {}
    public AppUsage(String packageName, String appName, long usedMillis, long limitMillis, boolean blocked, boolean studyBonus) {
        this.packageName = packageName;
        this.appName = appName;
        this.usedMillis = usedMillis;
        this.limitMillis = limitMillis;
        this.blocked = blocked;
        this.studyBonus = studyBonus;
    }
}

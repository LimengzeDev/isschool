package com.example.is.bean.utils;

public class UserHeadBean {
    private int badgeColor;
    private String badgeText;
    private String headUrl;
    private String userId;
    private String userName;

    public UserHeadBean(String str, String str2, String str3, String str4, int i) {
        this.userId = str;
        this.userName = str2;
        this.headUrl = str3;
        this.badgeText = str4;
        this.badgeColor = i;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getHeadUrl() {
        return this.headUrl;
    }

    public void setHeadUrl(String str) {
        this.headUrl = str;
    }

    public String getBadgeText() {
        return this.badgeText;
    }

    public void setBadgeText(String str) {
        this.badgeText = str;
    }

    public int getBadgeColor() {
        return this.badgeColor;
    }

    public void setBadgeColor(int i) {
        this.badgeColor = i;
    }
}
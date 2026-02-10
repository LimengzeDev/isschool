package com.example.is.bean.chat;

public class GroupUserInfoDomain {
    private int badgeColor;
    private String badgeText;
    private String groupId;
    private String userID;
    private String userImg;
    private String userName;

    public String getGroupId() {
        return this.groupId;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public String getUserID() {
        return this.userID;
    }

    public void setUserID(String str) {
        this.userID = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getUserImg() {
        return this.userImg;
    }

    public void setUserImg(String str) {
        this.userImg = str;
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
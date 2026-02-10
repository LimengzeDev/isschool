package com.xckj.isptchat.bean;

public class EaseAtUserBean {
    private String userId;
    private String userName;

    public EaseAtUserBean(String str, String str2) {
        this.userId = str;
        this.userName = str2;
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
}
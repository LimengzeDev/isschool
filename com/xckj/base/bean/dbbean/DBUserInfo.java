package com.xckj.base.bean.dbbean;

public class DBUserInfo {
    private String userid;
    private String userimage;
    private String username;

    public DBUserInfo(String str, String str2, String str3) {
        this.userid = str;
        this.username = str2;
        this.userimage = str3;
    }

    public String getUserid() {
        return this.userid;
    }

    public void setUserid(String str) {
        this.userid = str;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public String getUserimage() {
        return this.userimage;
    }

    public void setUserimage(String str) {
        this.userimage = str;
    }
}
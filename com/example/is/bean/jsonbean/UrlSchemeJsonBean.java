package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class UrlSchemeJsonBean {
    @SerializedName("slId")
    private String schoolID;
    @SerializedName("t")
    private long timestamp;
    @SerializedName("userId")
    private String userId;
    @SerializedName("password")
    private String userPassword;

    public String getSchoolID() {
        return this.schoolID;
    }

    public void setSchoolID(String str) {
        this.schoolID = str;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getUserPassword() {
        return this.userPassword;
    }

    public void setUserPassword(String str) {
        this.userPassword = str;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }
}
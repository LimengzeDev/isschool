package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class ChangeSchoolJsonBean {
    @SerializedName("current")
    private int current;
    @SerializedName("image")
    private String image;
    @SerializedName("posname")
    private String jobStr;
    @SerializedName("password")
    private String password;
    @SerializedName("schoolid")
    private String schoolId;
    @SerializedName("schoolname")
    private String schoolName;
    @SerializedName("userid")
    private String userId;
    @SerializedName("username")
    private String userName;

    public String getSchoolId() {
        return this.schoolId;
    }

    public void setSchoolId(String str) {
        this.schoolId = str;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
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

    public String getJobStr() {
        return this.jobStr;
    }

    public void setJobStr(String str) {
        this.jobStr = str;
    }

    public int getCurrent() {
        return this.current;
    }

    public void setCurrent(int i) {
        this.current = i;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public String getImage() {
        return this.image;
    }

    public void setImage(String str) {
        this.image = str;
    }
}
package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class FingerSelectUserJsonBean {
    @SerializedName("jtflag")
    private String jtflag;
    @SerializedName("sub_no")
    private String sub_no;
    @SerializedName("userID")
    private String userID;
    @SerializedName("userImg")
    private String userImg;
    @SerializedName("userName")
    private String userName;

    public String getJtflag() {
        return this.jtflag;
    }

    public void setJtflag(String str) {
        this.jtflag = str;
    }

    public String getSub_no() {
        return this.sub_no;
    }

    public void setSub_no(String str) {
        this.sub_no = str;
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
}
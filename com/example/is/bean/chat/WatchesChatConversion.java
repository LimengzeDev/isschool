package com.example.is.bean.chat;

public class WatchesChatConversion {
    private String huanxinID;
    private String initialLetter;
    private String pinyin;
    private String schoolName;
    private String userImg;
    private String userName;
    private String userPhone;

    public String getPinyin() {
        return this.pinyin;
    }

    public void setPinyin(String str) {
        this.pinyin = str;
    }

    public String getInitialLetter() {
        return this.initialLetter;
    }

    public void setInitialLetter(String str) {
        this.initialLetter = str;
    }

    public String getHuanxinID() {
        return this.huanxinID;
    }

    public void setHuanxinID(String str) {
        this.huanxinID = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
    }

    public String getUserImg() {
        return this.userImg;
    }

    public void setUserImg(String str) {
        this.userImg = str;
    }

    public String getUserPhone() {
        return this.userPhone;
    }

    public void setUserPhone(String str) {
        this.userPhone = str;
    }
}
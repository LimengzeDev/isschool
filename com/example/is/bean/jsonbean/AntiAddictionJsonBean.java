package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class AntiAddictionJsonBean {
    @SerializedName("currentDate")
    private String currentDate;
    @SerializedName("remainTime")
    private String remainTime;

    public String getRemainTime() {
        return this.remainTime;
    }

    public void setRemainTime(String str) {
        this.remainTime = str;
    }

    public String getCurrentDate() {
        return this.currentDate;
    }

    public void setCurrentDate(String str) {
        this.currentDate = str;
    }
}
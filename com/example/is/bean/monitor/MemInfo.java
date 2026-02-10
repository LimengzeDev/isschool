package com.example.is.bean.monitor;

import com.google.gson.annotations.SerializedName;

public class MemInfo {
    @SerializedName("right")
    private String right;
    @SerializedName("times")
    private String times;

    public String getRight() {
        return this.right;
    }

    public void setRight(String str) {
        this.right = str;
    }

    public String getTimes() {
        return this.times;
    }

    public void setTimes(String str) {
        this.times = str;
    }
}
package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class IPJsonBean {
    @SerializedName("IP")
    private String IP;

    public String getIP() {
        return this.IP;
    }

    public void setIP(String str) {
        this.IP = str;
    }
}
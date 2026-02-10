package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class CheckPhoneIdJsonBean {
    @SerializedName("flag")
    private String flag;

    public String getFlag() {
        return this.flag;
    }

    public void setFlag(String str) {
        this.flag = str;
    }
}
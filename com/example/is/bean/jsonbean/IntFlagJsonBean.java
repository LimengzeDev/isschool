package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class IntFlagJsonBean {
    @SerializedName("flag")
    private String flag;
    @SerializedName("msg")
    private String msg;

    public String getFlag() {
        return this.flag;
    }

    public void setFlag(String str) {
        this.flag = str;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
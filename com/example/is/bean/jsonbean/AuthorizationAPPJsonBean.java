package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class AuthorizationAPPJsonBean {
    @SerializedName("deadLine")
    private String deadLine;
    @SerializedName("msg")
    private String msg;
    @SerializedName("returnVal")
    private String returnVal;
    @SerializedName("state")
    private String state;

    public String getReturnVal() {
        return this.returnVal;
    }

    public void setReturnVal(String str) {
        this.returnVal = str;
    }

    public String getDeadLine() {
        return this.deadLine;
    }

    public void setDeadLine(String str) {
        this.deadLine = str;
    }

    public String getState() {
        return this.state;
    }

    public void setState(String str) {
        this.state = str;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
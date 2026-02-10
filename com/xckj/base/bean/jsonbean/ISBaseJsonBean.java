package com.xckj.base.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class ISBaseJsonBean {
    @SerializedName("data")
    private Object data;
    @SerializedName("msg")
    private String msg;
    @SerializedName("status")
    private int status;

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public Object getData() {
        return this.data;
    }

    public void setData(Object obj) {
        this.data = obj;
    }
}
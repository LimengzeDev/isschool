package com.example.is.bean.jsonbean;

import com.alipay.sdk.util.l;
import com.google.gson.annotations.SerializedName;

public class UpdatePhoneIdJsonBean {
    @SerializedName("flag")
    private int flag;
    @SerializedName("msg")
    private String msg;
    @SerializedName(l.c)
    private String result;

    public int getFlag() {
        return this.flag;
    }

    public void setFlag(int i) {
        this.flag = i;
    }

    public String getResult() {
        return this.result;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
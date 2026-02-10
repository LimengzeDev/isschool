package com.example.is.bean.jsonbean;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.google.gson.annotations.SerializedName;

public class SmsGetJsonBean {
    @SerializedName(JThirdPlatFormInterface.KEY_CODE)
    private int code;
    @SerializedName("msg")
    private String msg;
    @SerializedName(JThirdPlatFormInterface.KEY_TOKEN)
    private String token;

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int i) {
        this.code = i;
    }
}
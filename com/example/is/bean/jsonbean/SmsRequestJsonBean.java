package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class SmsRequestJsonBean {
    @SerializedName("tel")
    private String tel;
    @SerializedName("tocken")
    private String tocken;

    public String getTocken() {
        return this.tocken;
    }

    public void setTocken(String str) {
        this.tocken = str;
    }

    public String getTel() {
        return this.tel;
    }

    public void setTel(String str) {
        this.tel = str;
    }
}
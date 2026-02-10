package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class GetWxDataJsonBean {
    @SerializedName("wxflag")
    private String wxflag;
    @SerializedName("wxheadimgurl")
    private String wxheadimgurl;
    @SerializedName("wxnickname")
    private String wxnickname;

    public String getWxheadimgurl() {
        return this.wxheadimgurl;
    }

    public void setWxheadimgurl(String str) {
        this.wxheadimgurl = str;
    }

    public String getWxnickname() {
        return this.wxnickname;
    }

    public void setWxnickname(String str) {
        this.wxnickname = str;
    }

    public String getWxflag() {
        return this.wxflag;
    }

    public void setWxflag(String str) {
        this.wxflag = str;
    }
}
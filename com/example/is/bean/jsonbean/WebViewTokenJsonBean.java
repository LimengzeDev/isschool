package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class WebViewTokenJsonBean {
    @SerializedName("appname")
    private String appname;
    @SerializedName("sl_id")
    private String sl_id;
    @SerializedName("userid")
    private String userid;
    @SerializedName("version")
    private String version;

    public WebViewTokenJsonBean() {
    }

    public WebViewTokenJsonBean(String str, String str2, String str3, String str4) {
        this.sl_id = str;
        this.userid = str2;
        this.appname = str3;
        this.version = str4;
    }

    public String isSl_id() {
        return this.sl_id;
    }

    public void setSl_id(String str) {
        this.sl_id = str;
    }

    public String getUserid() {
        return this.userid;
    }

    public void setUserid(String str) {
        this.userid = str;
    }

    public String getSl_id() {
        return this.sl_id;
    }

    public String getAppname() {
        return this.appname;
    }

    public void setAppname(String str) {
        this.appname = str;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
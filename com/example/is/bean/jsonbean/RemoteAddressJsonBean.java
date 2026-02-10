package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class RemoteAddressJsonBean {
    @SerializedName("createtime")
    private String createtime;
    @SerializedName("pwd")
    private String pwd;
    @SerializedName("sl_id")
    private String sl_id;
    @SerializedName("url")
    private String url;
    @SerializedName("userid")
    private String userid;

    public String getSl_id() {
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

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getPwd() {
        return this.pwd;
    }

    public void setPwd(String str) {
        this.pwd = str;
    }

    public String getCreatetime() {
        return this.createtime;
    }

    public void setCreatetime(String str) {
        this.createtime = str;
    }
}
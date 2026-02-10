package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class ZanEntityJsonBean {
    @SerializedName("ctm")
    private String ctm;
    @SerializedName("id")
    private String id;
    @SerializedName("msgid")
    private String msgid;
    @SerializedName("sl_id")
    private String sl_id;
    @SerializedName("usericon")
    private String usericon;
    @SerializedName("userid")
    private String userid;
    @SerializedName("username")
    private String username;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getCtm() {
        return this.ctm;
    }

    public void setCtm(String str) {
        this.ctm = str;
    }

    public String getMsgid() {
        return this.msgid;
    }

    public void setMsgid(String str) {
        this.msgid = str;
    }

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

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public String getUsericon() {
        return this.usericon;
    }

    public void setUsericon(String str) {
        this.usericon = str;
    }
}
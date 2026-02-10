package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class GrabRedPacketDetailJsonBean {
    @SerializedName("rp_id")
    private String rp_id;
    @SerializedName("rpd_ctm")
    private String rpd_ctm;
    @SerializedName("rpd_id")
    private String rpd_id;
    @SerializedName("rpd_money")
    private String rpd_money;
    @SerializedName("sl_id")
    private String sl_id;
    @SerializedName("sl_name")
    private String sl_name;
    @SerializedName("userid")
    private String userid;
    @SerializedName("username")
    private String username;
    @SerializedName("userphoto")
    private String userphoto;

    public String getRpd_id() {
        return this.rpd_id;
    }

    public void setRpd_id(String str) {
        this.rpd_id = str;
    }

    public String getRp_id() {
        return this.rp_id;
    }

    public void setRp_id(String str) {
        this.rp_id = str;
    }

    public String getRpd_money() {
        return this.rpd_money;
    }

    public void setRpd_money(String str) {
        this.rpd_money = str;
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

    public String getSl_id() {
        return this.sl_id;
    }

    public void setSl_id(String str) {
        this.sl_id = str;
    }

    public String getSl_name() {
        return this.sl_name;
    }

    public void setSl_name(String str) {
        this.sl_name = str;
    }

    public String getUserphoto() {
        return this.userphoto;
    }

    public void setUserphoto(String str) {
        this.userphoto = str;
    }

    public String getRpd_ctm() {
        return this.rpd_ctm;
    }

    public void setRpd_ctm(String str) {
        this.rpd_ctm = str;
    }
}
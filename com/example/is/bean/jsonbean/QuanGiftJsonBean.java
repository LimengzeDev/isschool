package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class QuanGiftJsonBean {
    @SerializedName("bg_num")
    private int bg_num;
    @SerializedName("bg_price")
    private String bg_price;
    @SerializedName("pg_id")
    private String pg_id;
    @SerializedName("pg_img")
    private String pg_img;
    @SerializedName("pg_name")
    private String pg_name;
    @SerializedName("pg_order")
    private String pg_order;
    @SerializedName("pg_price")
    private String pg_price;
    @SerializedName("sl_id")
    private String sl_id;
    @SerializedName("userId")
    private String userId;
    @SerializedName("userName")
    private String userName;
    @SerializedName("userPhoto")
    private String userPhoto;

    public String getPg_id() {
        return this.pg_id;
    }

    public void setPg_id(String str) {
        this.pg_id = str;
    }

    public String getPg_name() {
        return this.pg_name;
    }

    public void setPg_name(String str) {
        this.pg_name = str;
    }

    public String getPg_img() {
        return this.pg_img;
    }

    public void setPg_img(String str) {
        this.pg_img = str;
    }

    public String getPg_price() {
        return this.pg_price;
    }

    public void setPg_price(String str) {
        this.pg_price = str;
    }

    public String getPg_order() {
        return this.pg_order;
    }

    public void setPg_order(String str) {
        this.pg_order = str;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getUserPhoto() {
        return this.userPhoto;
    }

    public void setUserPhoto(String str) {
        this.userPhoto = str;
    }

    public String getSl_id() {
        return this.sl_id;
    }

    public void setSl_id(String str) {
        this.sl_id = str;
    }

    public String getBg_price() {
        return this.bg_price;
    }

    public void setBg_price(String str) {
        this.bg_price = str;
    }

    public int getBg_num() {
        return this.bg_num;
    }

    public void setBg_num(int i) {
        this.bg_num = i;
    }
}
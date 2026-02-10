package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class ContactusPhoneJsonBean {
    @SerializedName("phone")
    private String phone;
    @SerializedName("username")
    private String username;

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
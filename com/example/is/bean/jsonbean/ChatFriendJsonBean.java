package com.example.is.bean.jsonbean;

import com.alipay.sdk.cons.c;
import com.alipay.sdk.packet.e;
import com.google.gson.annotations.SerializedName;

public class ChatFriendJsonBean {
    @SerializedName("friendid")
    private String friendid;
    @SerializedName(c.e)
    private String name;
    @SerializedName("photo")
    private String photo;
    @SerializedName("schoolname")
    private String schoolname;
    @SerializedName("tel")
    private String tel;
    @SerializedName(e.p)
    private String type;

    public String getFriendid() {
        return this.friendid;
    }

    public void setFriendid(String str) {
        this.friendid = str;
    }

    public String getSchoolname() {
        return this.schoolname;
    }

    public void setSchoolname(String str) {
        this.schoolname = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getPhoto() {
        return this.photo;
    }

    public void setPhoto(String str) {
        this.photo = str;
    }

    public String getTel() {
        return this.tel;
    }

    public void setTel(String str) {
        this.tel = str;
    }
}
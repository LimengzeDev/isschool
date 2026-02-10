package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class QuanUserConterJsonBean {
    @SerializedName("messagelist")
    private ArrayList<QuanItemJsonBean> messagelist;
    @SerializedName("photo")
    private String photo;
    @SerializedName("talkcount")
    private int talkcount;
    @SerializedName("username")
    private String username;
    @SerializedName("zancount")
    private int zancount;

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public int getTalkcount() {
        return this.talkcount;
    }

    public void setTalkcount(int i) {
        this.talkcount = i;
    }

    public String getPhoto() {
        return this.photo;
    }

    public void setPhoto(String str) {
        this.photo = str;
    }

    public int getZancount() {
        return this.zancount;
    }

    public void setZancount(int i) {
        this.zancount = i;
    }

    public ArrayList<QuanItemJsonBean> getMessagelist() {
        return this.messagelist;
    }

    public void setMessagelist(ArrayList<QuanItemJsonBean> arrayList) {
        this.messagelist = arrayList;
    }
}
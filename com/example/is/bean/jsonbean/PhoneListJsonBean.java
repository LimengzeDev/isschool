package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class PhoneListJsonBean {
    @SerializedName("list")
    private ArrayList<PhonePersonJsonBean> list;
    @SerializedName("notShowNumberApp")
    private int notShowNumberApp;
    @SerializedName("webURL")
    private String webURL;

    public String getWebURL() {
        return this.webURL;
    }

    public void setWebURL(String str) {
        this.webURL = str;
    }

    public int getNotShowNumberApp() {
        return this.notShowNumberApp;
    }

    public void setNotShowNumberApp(int i) {
        this.notShowNumberApp = i;
    }

    public ArrayList<PhonePersonJsonBean> getList() {
        return this.list;
    }

    public void setList(ArrayList<PhonePersonJsonBean> arrayList) {
        this.list = arrayList;
    }
}
package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class UpDateSchoolJsonBean {
    @SerializedName("cs_name")
    private String cs_name;
    @SerializedName("id")
    private String id;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getCs_name() {
        return this.cs_name;
    }

    public void setCs_name(String str) {
        this.cs_name = str;
    }
}
package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class QuanAreaJsonBean {
    @SerializedName("cl_id")
    private String clId;
    @SerializedName("cl_name")
    private String clName;
    @SerializedName("flag")
    private String flag;
    @SerializedName("right")
    private String right;

    public String getClId() {
        return this.clId;
    }

    public void setClId(String str) {
        this.clId = str;
    }

    public String getClName() {
        return this.clName;
    }

    public void setClName(String str) {
        this.clName = str;
    }

    public String getFlag() {
        return this.flag;
    }

    public void setFlag(String str) {
        this.flag = str;
    }

    public String getRight() {
        return this.right;
    }

    public void setRight(String str) {
        this.right = str;
    }
}
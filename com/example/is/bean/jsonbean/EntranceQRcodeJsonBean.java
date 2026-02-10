package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class EntranceQRcodeJsonBean {
    @SerializedName("img")
    private String img;
    @SerializedName("imgType")
    private String imgType;

    public String getImgType() {
        return this.imgType;
    }

    public void setImgType(String str) {
        this.imgType = str;
    }

    public String getImg() {
        return this.img;
    }

    public void setImg(String str) {
        this.img = str;
    }
}
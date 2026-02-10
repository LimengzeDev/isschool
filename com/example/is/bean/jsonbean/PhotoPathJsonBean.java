package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class PhotoPathJsonBean {
    @SerializedName("path")
    private String path;

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }
}
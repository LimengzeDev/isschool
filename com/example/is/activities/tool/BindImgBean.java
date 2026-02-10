package com.example.is.activities.tool;

import com.google.gson.annotations.SerializedName;

/* compiled from: BindWXWebviewActivity.java */
class BindImgBean {
    @SerializedName("filepath")
    private String filepath;

    BindImgBean() {
    }

    public String getFilepath() {
        return this.filepath;
    }

    public void setFilepath(String str) {
        this.filepath = str;
    }
}
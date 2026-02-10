package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class ScanIsHttpJsonBean {
    @SerializedName("flag")
    private String ptName;
    @SerializedName("url")
    private String url;

    public String getPtName() {
        return this.ptName;
    }

    public void setPtName(String str) {
        this.ptName = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
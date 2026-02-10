package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class JpushWebJsonBean {
    @SerializedName("params")
    private String params;
    @SerializedName("url")
    private String url;

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getParams() {
        return this.params;
    }

    public void setParams(String str) {
        this.params = str;
    }
}
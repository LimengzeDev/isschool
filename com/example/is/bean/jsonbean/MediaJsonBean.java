package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class MediaJsonBean {
    @SerializedName("filename")
    private String fileName;
    @SerializedName("img")
    private String imgPath;
    @SerializedName("localurl")
    private String localUrl;
    @SerializedName("url")
    private String url;

    public String getFileName() {
        return this.fileName;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public String getLocalUrl() {
        return this.localUrl;
    }

    public void setLocalUrl(String str) {
        this.localUrl = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getImgPath() {
        return this.imgPath;
    }

    public void setImgPath(String str) {
        this.imgPath = str;
    }
}
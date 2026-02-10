package com.example.is.bean.utils;

public class Icon {
    private int imageResId;
    private String imageUrl;
    private String param;
    private String str;
    private int stringResId;
    private int type = 0;
    private String url;

    public Icon(String str, String str2, String str3, String str4) {
        this.imageUrl = str;
        this.str = str2;
        this.url = str3;
        this.param = str4;
    }

    public Icon(int i, int i2, String str, String str2) {
        this.imageResId = i;
        this.stringResId = i2;
        this.url = str;
        this.param = str2;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public String getStr() {
        return this.str;
    }

    public void setStr(String str) {
        this.str = str;
    }

    public int getImageResId() {
        return this.imageResId;
    }

    public void setImageResId(int i) {
        this.imageResId = i;
    }

    public int getStringResId() {
        return this.stringResId;
    }

    public void setStringResId(int i) {
        this.stringResId = i;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getParam() {
        return this.param;
    }

    public void setParam(String str) {
        this.param = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }
}
package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class DesktopSecondJsonBean {
    @SerializedName("iconPath")
    private String image;
    @SerializedName("newContent")
    private String message;
    @SerializedName("iconName")
    private String mname;
    @SerializedName("param")
    private String param;
    @SerializedName("linkStr")
    private String viewname;

    public String getMname() {
        return this.mname;
    }

    public void setMname(String str) {
        this.mname = str;
    }

    public String getViewname() {
        return this.viewname;
    }

    public void setViewname(String str) {
        this.viewname = str;
    }

    public String getImage() {
        return this.image;
    }

    public void setImage(String str) {
        this.image = str;
    }

    public String getParam() {
        return this.param;
    }

    public void setParam(String str) {
        this.param = str;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }
}
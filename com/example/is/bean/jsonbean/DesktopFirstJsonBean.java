package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class DesktopFirstJsonBean {
    public final String EDIT_IMAGE_VIEW_NAME = "selfModule.view";
    @SerializedName("image")
    private String image;
    @SerializedName("mname")
    private String mname;
    @SerializedName("param")
    private String param;
    @SerializedName("viewname")
    private String viewname;

    public DesktopFirstJsonBean() {
    }

    public DesktopFirstJsonBean(String str, String str2, String str3, String str4) {
        this.mname = str;
        this.viewname = str2;
        this.image = str3;
        this.param = str4;
    }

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
}
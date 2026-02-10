package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class DesktopThirdJsonBean {
    @SerializedName("newContent")
    private String content;
    @SerializedName("iconPath")
    private String imagePath;
    @SerializedName("isnew")
    private boolean isNew;
    @SerializedName("newDateStr")
    private String lastTime;
    @SerializedName("param")
    private String params;
    @SerializedName("iconName")
    private String title;
    @SerializedName("unCount")
    private String unCount;
    @SerializedName("linkStr")
    private String viewName;

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getLastTime() {
        return this.lastTime;
    }

    public void setLastTime(String str) {
        this.lastTime = str;
    }

    public String getImagePath() {
        return this.imagePath;
    }

    public void setImagePath(String str) {
        this.imagePath = str;
    }

    public String getViewName() {
        return this.viewName;
    }

    public void setViewName(String str) {
        this.viewName = str;
    }

    public String getParams() {
        return this.params;
    }

    public void setParams(String str) {
        this.params = str;
    }

    public boolean isNew() {
        return this.isNew;
    }

    public void setNew(boolean z) {
        this.isNew = z;
    }

    public String getUnCount() {
        return this.unCount;
    }

    public void setUnCount(String str) {
        this.unCount = str;
    }
}
package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class LinkCardMessageJsonBean {
    @SerializedName("contentStr")
    private String contentStr;
    @SerializedName("customizeMessageType")
    private String customizeMessageType;
    @SerializedName("iconUrl")
    private String iconUrl;
    @SerializedName("imgUrl")
    private String imgUrl;
    @SerializedName("linkUrl")
    private String linkUrl;
    @SerializedName("titleStr")
    private String titleStr;

    public String getCustomizeMessageType() {
        return this.customizeMessageType;
    }

    public void setCustomizeMessageType(String str) {
        this.customizeMessageType = str;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public String getContentStr() {
        return this.contentStr;
    }

    public void setContentStr(String str) {
        this.contentStr = str;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public String getTitleStr() {
        return this.titleStr;
    }

    public void setTitleStr(String str) {
        this.titleStr = str;
    }
}
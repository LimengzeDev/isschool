package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class WechatOpenAppExtJsonBean {
    @SerializedName("launcherFlag")
    private String viewFlag;
    @SerializedName("launcherParam")
    private String viewParam;

    public String getViewFlag() {
        return this.viewFlag;
    }

    public void setViewFlag(String str) {
        this.viewFlag = str;
    }

    public String getViewParam() {
        return this.viewParam;
    }

    public void setViewParam(String str) {
        this.viewParam = str;
    }
}
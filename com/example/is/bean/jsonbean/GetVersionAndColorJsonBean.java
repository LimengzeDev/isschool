package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class GetVersionAndColorJsonBean {
    @SerializedName("downloadUrl")
    private String downloadUrl;
    @SerializedName("installtype")
    private int installtype;
    @SerializedName("privacyPolicyVersion")
    private String serveTacticsVersion;
    @SerializedName("testversion")
    private String testversion;
    @SerializedName("version")
    private String version;
    @SerializedName("yearColor")
    private String yearColor;

    public String getYearColor() {
        return this.yearColor;
    }

    public void setYearColor(String str) {
        this.yearColor = str;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public String getTestversion() {
        return this.testversion;
    }

    public void setTestversion(String str) {
        this.testversion = str;
    }

    public int getInstalltype() {
        return this.installtype;
    }

    public void setInstalltype(int i) {
        this.installtype = i;
    }

    public String getServeTacticsVersion() {
        return this.serveTacticsVersion;
    }

    public void setServeTacticsVersion(String str) {
        this.serveTacticsVersion = str;
    }
}
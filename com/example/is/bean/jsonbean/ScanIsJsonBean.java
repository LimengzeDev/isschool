package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class ScanIsJsonBean {
    public static final int SCAN_IS_LOCAL_VERSION = 2;
    @SerializedName("data")
    private String data;
    @SerializedName("encryptionPeople")
    private String encryptionPeople;
    @SerializedName("ptName")
    private String ptName;
    @SerializedName("version")
    private int version;

    public String getPtName() {
        return this.ptName;
    }

    public void setPtName(String str) {
        this.ptName = str;
    }

    public int getVersion() {
        return this.version;
    }

    public void setVersion(int i) {
        this.version = i;
    }

    public String getEncryptionPeople() {
        return this.encryptionPeople;
    }

    public void setEncryptionPeople(String str) {
        this.encryptionPeople = str;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String str) {
        this.data = str;
    }
}
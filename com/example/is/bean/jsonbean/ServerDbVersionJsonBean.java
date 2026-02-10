package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class ServerDbVersionJsonBean {
    @SerializedName("version")
    private String version;

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
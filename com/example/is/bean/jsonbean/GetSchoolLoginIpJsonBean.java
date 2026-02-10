package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class GetSchoolLoginIpJsonBean {
    @SerializedName("cs_webserver")
    private Object cs_webserver;
    @SerializedName("id")
    private String id;

    public Object getCs_webserver() {
        return this.cs_webserver;
    }

    public void setCs_webserver(Object obj) {
        this.cs_webserver = obj;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }
}
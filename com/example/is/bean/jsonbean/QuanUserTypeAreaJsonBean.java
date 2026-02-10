package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class QuanUserTypeAreaJsonBean {
    @SerializedName("usertype")
    private String typeId;
    @SerializedName("usertypename")
    private String typeName;

    public String getTypeId() {
        return this.typeId;
    }

    public void setTypeId(String str) {
        this.typeId = str;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }
}
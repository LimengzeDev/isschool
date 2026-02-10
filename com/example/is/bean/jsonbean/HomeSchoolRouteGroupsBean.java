package com.example.is.bean.jsonbean;

import com.alipay.sdk.packet.e;
import com.google.gson.annotations.SerializedName;

public class HomeSchoolRouteGroupsBean {
    @SerializedName("isEdit")
    private String isEdit;
    @SerializedName(e.p)
    private String type;
    @SerializedName("typeName")
    private String typeName;

    public String getTypeName() {
        return this.typeName;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }

    public String getIsEdit() {
        return this.isEdit;
    }

    public void setIsEdit(String str) {
        this.isEdit = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }
}
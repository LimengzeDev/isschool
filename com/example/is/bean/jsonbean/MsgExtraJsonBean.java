package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class MsgExtraJsonBean {
    @SerializedName("isblock")
    private boolean isblock;

    public boolean isblock() {
        return this.isblock;
    }

    public void setIsblock(boolean z) {
        this.isblock = z;
    }
}
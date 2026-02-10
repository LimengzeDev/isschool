package com.xckj.isptchat.bean;

import com.google.gson.annotations.SerializedName;
import com.xckj.base.Constant.ISKeyConstant;

public class EMGroupExtJsonBean {
    @SerializedName(ISKeyConstant.KEY_HTTP_BLOCK_MESSAGE_TYPE)
    private String type;

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }
}
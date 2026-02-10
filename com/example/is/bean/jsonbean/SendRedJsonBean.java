package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class SendRedJsonBean {
    @SerializedName("flag")
    private boolean flag;
    @SerializedName("rp_id")
    private String rp_id;

    public boolean isFlag() {
        return this.flag;
    }

    public void setFlag(boolean z) {
        this.flag = z;
    }

    public String getRp_id() {
        return this.rp_id;
    }

    public void setRp_id(String str) {
        this.rp_id = str;
    }
}
package com.example.is.bean.jsonbean;

import com.alipay.sdk.util.l;
import com.google.gson.annotations.SerializedName;

public class ChatFavoriteFileJsonBean {
    @SerializedName("flag")
    private boolean flag;
    @SerializedName("gcf_tmp_id")
    private String gcf_tmp_id;
    @SerializedName("msg")
    private String msg;
    @SerializedName(l.c)
    private String result;

    public boolean isFlag() {
        return this.flag;
    }

    public void setFlag(boolean z) {
        this.flag = z;
    }

    public String getResult() {
        return this.result;
    }

    public void setResult(String str) {
        this.result = str;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public String getGcf_tmp_id() {
        return this.gcf_tmp_id;
    }

    public void setGcf_tmp_id(String str) {
        this.gcf_tmp_id = str;
    }
}
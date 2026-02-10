package com.example.is.bean.jsonbean;

import com.alipay.sdk.util.l;
import com.google.gson.annotations.SerializedName;

public class WXBindingJsonBean {
    @SerializedName("userimg")
    private String bindingImg;
    @SerializedName(l.c)
    private String bindingResult;

    public String getBindingResult() {
        return this.bindingResult;
    }

    public String getBindingImg() {
        return this.bindingImg;
    }
}
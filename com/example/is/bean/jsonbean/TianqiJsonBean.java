package com.example.is.bean.jsonbean;

import com.alipay.sdk.packet.e;
import com.google.gson.annotations.SerializedName;

public class TianqiJsonBean {
    @SerializedName("fengli")
    private String fengli;
    @SerializedName("fengxiang")
    private String fengxiang;
    @SerializedName(e.p)
    private String type;
    @SerializedName("wendu")
    private String wendu;

    public String getWendu() {
        return this.wendu;
    }

    public void setWendu(String str) {
        this.wendu = str;
    }

    public String getFengxiang() {
        return this.fengxiang;
    }

    public void setFengxiang(String str) {
        this.fengxiang = str;
    }

    public String getFengli() {
        return this.fengli;
    }

    public void setFengli(String str) {
        this.fengli = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }
}
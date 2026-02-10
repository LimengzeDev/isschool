package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class GrabRedPacketJsonBean {
    @SerializedName("flag")
    private boolean flag;
    @SerializedName("redPacketDetail")
    private GrabRedPacketDetailJsonBean redPacketDetail;

    public boolean isFlag() {
        return this.flag;
    }

    public void setFlag(boolean z) {
        this.flag = z;
    }

    public GrabRedPacketDetailJsonBean getRedPacketDetail() {
        return this.redPacketDetail;
    }

    public void setRedPacketDetail(GrabRedPacketDetailJsonBean grabRedPacketDetailJsonBean) {
        this.redPacketDetail = grabRedPacketDetailJsonBean;
    }
}
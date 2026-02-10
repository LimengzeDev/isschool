package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class CanOpenInAppJsonBean {
    @SerializedName("access")
    private boolean access;
    @SerializedName("canCount")
    private int canCount;
    @SerializedName("openCount")
    private int openCount;

    public boolean isAccess() {
        return this.access;
    }

    public void setAccess(boolean z) {
        this.access = z;
    }

    public int getCanCount() {
        return this.canCount;
    }

    public void setCanCount(int i) {
        this.canCount = i;
    }

    public int getOpenCount() {
        return this.openCount;
    }

    public void setOpenCount(int i) {
        this.openCount = i;
    }
}
package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class AdvertJsonBean {
    @SerializedName("adId")
    private int adId;
    @SerializedName("adUrl")
    private String advertshowUrl;
    @SerializedName("adOpen")
    private int needShowAdvert;
    @SerializedName("adLock")
    private int repeatAdvert;

    public int getAdId() {
        return this.adId;
    }

    public void setAdId(int i) {
        this.adId = i;
    }

    public int getNeedShowAdvert() {
        return this.needShowAdvert;
    }

    public void setNeedShowAdvert(int i) {
        this.needShowAdvert = i;
    }

    public String getAdvertshowUrl() {
        return this.advertshowUrl;
    }

    public void setAdvertshowUrl(String str) {
        this.advertshowUrl = str;
    }

    public int getRepeatAdvert() {
        return this.repeatAdvert;
    }

    public void setRepeatAdvert(int i) {
        this.repeatAdvert = i;
    }
}
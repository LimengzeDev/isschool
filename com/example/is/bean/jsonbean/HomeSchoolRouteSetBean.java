package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class HomeSchoolRouteSetBean {
    @SerializedName("areaLocationVOS")
    private ArrayList<LocationVOS> areaLocationVOS;
    @SerializedName("areaName")
    private String areaName;
    @SerializedName("areaScope")
    private String areaScope;
    @SerializedName("areaSite")
    private String areaSite;
    @SerializedName("areaType")
    private String areaType;
    @SerializedName("id")
    private String id;
    @SerializedName("slId")
    private String slId;
    @SerializedName("userId")
    private String userId;

    public HomeSchoolRouteSetBean() {
    }

    public HomeSchoolRouteSetBean(String str, String str2, String str3, String str4, String str5, String str6, ArrayList<LocationVOS> arrayList) {
        this.areaType = str;
        this.areaName = str2;
        this.areaScope = str3;
        this.areaSite = str4;
        this.areaLocationVOS = arrayList;
        this.userId = str6;
        this.slId = str5;
    }

    public String getAreaType() {
        return this.areaType;
    }

    public void setAreaType(String str) {
        this.areaType = str;
    }

    public String getAreaName() {
        return this.areaName;
    }

    public void setAreaName(String str) {
        this.areaName = str;
    }

    public String getAreaScope() {
        return this.areaScope;
    }

    public void setAreaScope(String str) {
        this.areaScope = str;
    }

    public String getAreaSite() {
        return this.areaSite;
    }

    public void setAreaSite(String str) {
        this.areaSite = str;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getSlId() {
        return this.slId;
    }

    public void setSlId(String str) {
        this.slId = str;
    }

    public ArrayList<LocationVOS> getAreaLocationVOS() {
        return this.areaLocationVOS;
    }

    public void setAreaLocationVOS(ArrayList<LocationVOS> arrayList) {
        this.areaLocationVOS = arrayList;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public static class LocationVOS {
        @SerializedName("areaStatus")
        private String areaStatus;
        @SerializedName("latitude")
        private String latitude;
        @SerializedName("longitude")
        private String longitude;

        public LocationVOS() {
        }

        public LocationVOS(String str, String str2, String str3) {
            this.areaStatus = str;
            this.longitude = str2;
            this.latitude = str3;
        }

        public String getAreaStatus() {
            return this.areaStatus;
        }

        public void setAreaStatus(String str) {
            this.areaStatus = str;
        }

        public String getLongitude() {
            return this.longitude;
        }

        public void setLongitude(String str) {
            this.longitude = str;
        }

        public String getLatitude() {
            return this.latitude;
        }

        public void setLatitude(String str) {
            this.latitude = str;
        }
    }
}
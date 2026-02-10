package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class HomeSchoolRouteDataItem {
    @SerializedName("areaLocationVOS")
    private ArrayList<LocationVOS> areaLocationVOS;
    @SerializedName("areaName")
    private String areaName;
    @SerializedName("areaScope")
    private String areaScope;
    @SerializedName("areaSite")
    private String areaSite;
    @SerializedName("areaStatus")
    private String areaStatus;
    @SerializedName("areaType")
    private String areaType;
    @SerializedName("id")
    private String id;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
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

    public String getAreaStatus() {
        return this.areaStatus;
    }

    public void setAreaStatus(String str) {
        this.areaStatus = str;
    }

    public ArrayList<LocationVOS> getAreaLocationVOS() {
        return this.areaLocationVOS;
    }

    public void setAreaLocationVOS(ArrayList<LocationVOS> arrayList) {
        this.areaLocationVOS = arrayList;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class LocationVOS {
        @SerializedName("areaGroupId")
        private String areaGroupId;
        @SerializedName("areaStatus")
        private String areaStatus;
        @SerializedName("id")
        private String id;
        @SerializedName("latitude")
        private String latitude;
        @SerializedName("longitude")
        private String longitude;

        public LocationVOS() {
        }

        public String getId() {
            return this.id;
        }

        public void setId(String str) {
            this.id = str;
        }

        public String getAreaGroupId() {
            return this.areaGroupId;
        }

        public void setAreaGroupId(String str) {
            this.areaGroupId = str;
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
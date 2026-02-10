package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class KaoqinHistoryBean {
    @SerializedName("buttonStatus")
    private int buttonStatus;
    @SerializedName("currentDate")
    private String currentDate;
    @SerializedName("groupname")
    private String groupname;
    @SerializedName("kaoqinset")
    private String kaoqinset;
    @SerializedName("kaoqinsetid")
    private String kaoqinsetid;
    @SerializedName("photo")
    private String photo;
    @SerializedName("recordlist")
    private ArrayList<HisroryItemBean> recordlist;
    @SerializedName("username")
    private String username;

    public String getKaoqinset() {
        return this.kaoqinset;
    }

    public void setKaoqinset(String str) {
        this.kaoqinset = str;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public String getKaoqinsetid() {
        return this.kaoqinsetid;
    }

    public void setKaoqinsetid(String str) {
        this.kaoqinsetid = str;
    }

    public String getCurrentDate() {
        return this.currentDate;
    }

    public void setCurrentDate(String str) {
        this.currentDate = str;
    }

    public String getGroupname() {
        return this.groupname;
    }

    public void setGroupname(String str) {
        this.groupname = str;
    }

    public String getPhoto() {
        return this.photo;
    }

    public void setPhoto(String str) {
        this.photo = str;
    }

    public int getButtonStatus() {
        return this.buttonStatus;
    }

    public void setButtonStatus(int i) {
        this.buttonStatus = i;
    }

    public ArrayList<HisroryItemBean> getRecordlist() {
        return this.recordlist;
    }

    public void setRecordlist(ArrayList<HisroryItemBean> arrayList) {
        this.recordlist = arrayList;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class HisroryItemBean {
        @SerializedName("flashFlag")
        private int flashFlag;
        @SerializedName("kaoqin")
        private String kaoqin;
        @SerializedName("site")
        private String site;
        @SerializedName("time")
        private String time;

        public HisroryItemBean() {
        }

        public String getSite() {
            return this.site;
        }

        public void setSite(String str) {
            this.site = str;
        }

        public String getTime() {
            return this.time;
        }

        public void setTime(String str) {
            this.time = str;
        }

        public String getKaoqin() {
            return this.kaoqin;
        }

        public void setKaoqin(String str) {
            this.kaoqin = str;
        }

        public int getFlashFlag() {
            return this.flashFlag;
        }

        public void setFlashFlag(int i) {
            this.flashFlag = i;
        }
    }
}
package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class DakaMapJsonBean {
    @SerializedName("dakaflag")
    private String dakaflag;
    @SerializedName("kaoqinset")
    private String kaoqinset;
    @SerializedName("kaoqinsetid")
    private String kaoqinsetid;
    @SerializedName("lplist")
    private ArrayList<KaoqinPlaceBean> lplist;
    @SerializedName("photosFlag")
    private String photosFlag;

    public String getKaoqinsetid() {
        return this.kaoqinsetid;
    }

    public void setKaoqinsetid(String str) {
        this.kaoqinsetid = str;
    }

    public String getDakaflag() {
        return this.dakaflag;
    }

    public void setDakaflag(String str) {
        this.dakaflag = str;
    }

    public String getKaoqinset() {
        return this.kaoqinset;
    }

    public void setKaoqinset(String str) {
        this.kaoqinset = str;
    }

    public String getPhotosFlag() {
        return this.photosFlag;
    }

    public void setPhotosFlag(String str) {
        this.photosFlag = str;
    }

    public ArrayList<KaoqinPlaceBean> getLplist() {
        return this.lplist;
    }

    public void setLplist(ArrayList<KaoqinPlaceBean> arrayList) {
        this.lplist = arrayList;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class KaoqinPlaceBean {
        @SerializedName("ap_group")
        private String ap_group;
        @SerializedName("ap_id")
        private String ap_id;
        @SerializedName("ap_latitude")
        private String ap_latitude;
        @SerializedName("ap_longitude")
        private String ap_longitude;
        @SerializedName("ap_name")
        private String ap_name;
        @SerializedName("ap_scope")
        private String ap_scope;
        @SerializedName("ap_site")
        private String ap_site;
        @SerializedName("ap_time")
        private String ap_time;
        @SerializedName("ap_userid")
        private String ap_userid;

        public KaoqinPlaceBean() {
        }

        public String getAp_id() {
            return this.ap_id;
        }

        public void setAp_id(String str) {
            this.ap_id = str;
        }

        public String getAp_group() {
            return this.ap_group;
        }

        public void setAp_group(String str) {
            this.ap_group = str;
        }

        public String getAp_name() {
            return this.ap_name;
        }

        public void setAp_name(String str) {
            this.ap_name = str;
        }

        public String getAp_scope() {
            return this.ap_scope;
        }

        public void setAp_scope(String str) {
            this.ap_scope = str;
        }

        public String getAp_longitude() {
            return this.ap_longitude;
        }

        public void setAp_longitude(String str) {
            this.ap_longitude = str;
        }

        public String getAp_latitude() {
            return this.ap_latitude;
        }

        public void setAp_latitude(String str) {
            this.ap_latitude = str;
        }

        public String getAp_site() {
            return this.ap_site;
        }

        public void setAp_site(String str) {
            this.ap_site = str;
        }

        public String getAp_userid() {
            return this.ap_userid;
        }

        public void setAp_userid(String str) {
            this.ap_userid = str;
        }

        public String getAp_time() {
            return this.ap_time;
        }

        public void setAp_time(String str) {
            this.ap_time = str;
        }
    }
}
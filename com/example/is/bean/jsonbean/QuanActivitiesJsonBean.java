package com.example.is.bean.jsonbean;

import com.alipay.sdk.util.l;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

public class QuanActivitiesJsonBean implements Serializable {
    @SerializedName(l.c)
    private ArrayList<QuanActivityBean> result;

    public ArrayList<QuanActivityBean> getResult() {
        return this.result;
    }

    public void setResult(ArrayList<QuanActivityBean> arrayList) {
        this.result = arrayList;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class QuanActivityBean implements Serializable {
        private static final long serialVersionUID = 1;
        @SerializedName("activity_endtime")
        private String activity_endtime;
        @SerializedName("activity_id")
        private String activity_id;
        @SerializedName("activity_isopen")
        private String activity_isopen;
        @SerializedName("activity_remarks")
        private String activity_remarks;
        @SerializedName("activity_slid")
        private String activity_slid;
        @SerializedName("activity_starttime")
        private String activity_starttime;
        @SerializedName("activity_title")
        private String activity_title;
        @SerializedName("activity_userid")
        private String activity_userid;
        @SerializedName("activity_vote_number")
        private String activity_vote_number;
        @SerializedName("right")
        private String right;

        public QuanActivityBean() {
        }

        public String getActivity_id() {
            return this.activity_id;
        }

        public void setActivity_id(String str) {
            this.activity_id = str;
        }

        public String getActivity_title() {
            return this.activity_title;
        }

        public void setActivity_title(String str) {
            this.activity_title = str;
        }

        public String getActivity_isopen() {
            return this.activity_isopen;
        }

        public void setActivity_isopen(String str) {
            this.activity_isopen = str;
        }

        public String getActivity_starttime() {
            return this.activity_starttime;
        }

        public void setActivity_starttime(String str) {
            this.activity_starttime = str;
        }

        public String getActivity_endtime() {
            return this.activity_endtime;
        }

        public void setActivity_endtime(String str) {
            this.activity_endtime = str;
        }

        public String getActivity_remarks() {
            return this.activity_remarks;
        }

        public void setActivity_remarks(String str) {
            this.activity_remarks = str;
        }

        public String getActivity_vote_number() {
            return this.activity_vote_number;
        }

        public void setActivity_vote_number(String str) {
            this.activity_vote_number = str;
        }

        public String getRight() {
            return this.right;
        }

        public void setRight(String str) {
            this.right = str;
        }

        public String getActivity_userid() {
            return this.activity_userid;
        }

        public void setActivity_userid(String str) {
            this.activity_userid = str;
        }

        public String getActivity_slid() {
            return this.activity_slid;
        }

        public void setActivity_slid(String str) {
            this.activity_slid = str;
        }
    }
}
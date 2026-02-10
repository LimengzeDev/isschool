package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class ChatAddFriendListJsonBean {
    @SerializedName("list")
    private ArrayList<ChatAddFriendJsonBean> list;

    public ArrayList<ChatAddFriendJsonBean> getList() {
        return this.list;
    }

    public void setList(ArrayList<ChatAddFriendJsonBean> arrayList) {
        this.list = arrayList;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class ChatAddFriendJsonBean {
        @SerializedName("photo")
        private String photo;
        @SerializedName("schoolName")
        private String schoolName;
        @SerializedName("schoolid")
        private String schoolid;
        @SerializedName("userid")
        private String userid;
        @SerializedName("username")
        private String username;

        public ChatAddFriendJsonBean() {
        }

        public String getUserid() {
            return this.userid;
        }

        public void setUserid(String str) {
            this.userid = str;
        }

        public String getUsername() {
            return this.username;
        }

        public void setUsername(String str) {
            this.username = str;
        }

        public String getPhoto() {
            return this.photo;
        }

        public void setPhoto(String str) {
            this.photo = str;
        }

        public String getSchoolid() {
            return this.schoolid;
        }

        public void setSchoolid(String str) {
            this.schoolid = str;
        }

        public String getSchoolName() {
            return this.schoolName;
        }

        public void setSchoolName(String str) {
            this.schoolName = str;
        }
    }
}
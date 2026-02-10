package com.example.is.bean.jsonbean;

import com.example.is.utils.ui.badge.shortcutbadger.impl.NewHtcHomeBadger;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class ChatGroupDetailsJsonBean {
    @SerializedName(NewHtcHomeBadger.COUNT)
    private int count;
    @SerializedName("list")
    private ArrayList<GroupUserJsonBean> list;

    public int getCount() {
        return this.count;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public ArrayList<GroupUserJsonBean> getList() {
        return this.list;
    }

    public void setList(ArrayList<GroupUserJsonBean> arrayList) {
        this.list = arrayList;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class GroupUserJsonBean {
        @SerializedName("badgeColor")
        private String badgeColor;
        @SerializedName("badgeText")
        private String badgeText;
        @SerializedName("chatroomid")
        private String chatroomid;
        @SerializedName("nickname")
        private String nickname;
        @SerializedName("photo")
        private String photo;
        @SerializedName("reguserid")
        private String reguserid;
        @SerializedName("whiteList")
        private int whiteList;

        public GroupUserJsonBean() {
        }

        public String getChatroomid() {
            return this.chatroomid;
        }

        public void setChatroomid(String str) {
            this.chatroomid = str;
        }

        public String getReguserid() {
            return this.reguserid;
        }

        public void setReguserid(String str) {
            this.reguserid = str;
        }

        public String getNickname() {
            return this.nickname;
        }

        public void setNickname(String str) {
            this.nickname = str;
        }

        public String getPhoto() {
            return this.photo;
        }

        public void setPhoto(String str) {
            this.photo = str;
        }

        public String getBadgeText() {
            return this.badgeText;
        }

        public void setBadgeText(String str) {
            this.badgeText = str;
        }

        public String getBadgeColor() {
            return this.badgeColor;
        }

        public void setBadgeColor(String str) {
            this.badgeColor = str;
        }

        public int getWhiteList() {
            return this.whiteList;
        }

        public void setWhiteList(int i) {
            this.whiteList = i;
        }
    }
}
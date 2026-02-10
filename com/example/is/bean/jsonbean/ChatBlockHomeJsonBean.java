package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

public class ChatBlockHomeJsonBean {
    @SerializedName("adminlist")
    private ArrayList<ChatBlockUserBean> adminlist;
    @SerializedName("darkRoom")
    private boolean darkRoom;
    @SerializedName("darkRoomlist")
    private ArrayList<ChatBlockUserBean> darkRoomlist;
    @SerializedName("msg")
    private String msg;
    @SerializedName("status")
    private int status;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class ChatBlockUserBean {
        @SerializedName("userid")
        private String userid;
        @SerializedName("username")
        private String username;

        public ChatBlockUserBean() {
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
    }

    public ArrayList<ChatBlockUserBean> getDarkRoomlist() {
        return this.darkRoomlist;
    }

    public void setDarkRoomlist(ArrayList<ChatBlockUserBean> arrayList) {
        this.darkRoomlist = arrayList;
    }

    public ArrayList<ChatBlockUserBean> getAdminlist() {
        return this.adminlist;
    }

    public void setAdminlist(ArrayList<ChatBlockUserBean> arrayList) {
        this.adminlist = arrayList;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public boolean isDarkRoom() {
        return this.darkRoom;
    }

    public void setDarkRoom(boolean z) {
        this.darkRoom = z;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }
}
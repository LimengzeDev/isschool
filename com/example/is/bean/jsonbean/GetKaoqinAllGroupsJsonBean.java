package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class GetKaoqinAllGroupsJsonBean {
    @SerializedName("groupid")
    private String groupid;
    @SerializedName("groupname")
    private String groupname;

    public String getGroupid() {
        return this.groupid;
    }

    public void setGroupid(String str) {
        this.groupid = str;
    }

    public String getGroupname() {
        return this.groupname;
    }

    public void setGroupname(String str) {
        this.groupname = str;
    }
}
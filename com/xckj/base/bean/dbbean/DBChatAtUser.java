package com.xckj.base.bean.dbbean;

public class DBChatAtUser {
    private String groupid;
    private Long id;
    private String userid;

    public DBChatAtUser(Long l, String str, String str2) {
        this.id = l;
        this.groupid = str;
        this.userid = str2;
    }

    public DBChatAtUser(String str, String str2) {
        this.groupid = str;
        this.userid = str2;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public String getGroupid() {
        return this.groupid;
    }

    public void setGroupid(String str) {
        this.groupid = str;
    }

    public String getUserid() {
        return this.userid;
    }

    public void setUserid(String str) {
        this.userid = str;
    }
}
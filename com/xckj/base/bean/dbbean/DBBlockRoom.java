package com.xckj.base.bean.dbbean;

public class DBBlockRoom {
    private String chatroomid;
    private Long id;
    private Long state;
    private String userchatid;

    public DBBlockRoom(String str, String str2, Long l) {
        this.chatroomid = str;
        this.userchatid = str2;
        this.state = l;
    }

    public DBBlockRoom(Long l, String str, String str2, Long l2) {
        this.id = l;
        this.chatroomid = str;
        this.userchatid = str2;
        this.state = l2;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public String getChatroomid() {
        return this.chatroomid;
    }

    public void setChatroomid(String str) {
        this.chatroomid = str;
    }

    public String getUserchatid() {
        return this.userchatid;
    }

    public void setUserchatid(String str) {
        this.userchatid = str;
    }

    public Long getState() {
        return this.state;
    }

    public void setState(Long l) {
        this.state = l;
    }
}
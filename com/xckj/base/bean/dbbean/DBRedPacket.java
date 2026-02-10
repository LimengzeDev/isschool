package com.xckj.base.bean.dbbean;

public class DBRedPacket {
    private Long id;
    private String money;
    private String msgid;
    private String rpid;
    private String schoolid;
    private Long state;
    private String userid;

    public DBRedPacket(String str, String str2, String str3, Long l, String str4, String str5) {
        this.msgid = str;
        this.rpid = str2;
        this.money = str3;
        this.state = l;
        this.userid = str4;
        this.schoolid = str5;
    }

    public DBRedPacket(Long l, String str, String str2, String str3, Long l2, String str4, String str5) {
        this.id = l;
        this.msgid = str;
        this.rpid = str2;
        this.money = str3;
        this.state = l2;
        this.userid = str4;
        this.schoolid = str5;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public String getMsgid() {
        return this.msgid;
    }

    public void setMsgid(String str) {
        this.msgid = str;
    }

    public String getRpid() {
        return this.rpid;
    }

    public void setRpid(String str) {
        this.rpid = str;
    }

    public String getMoney() {
        return this.money;
    }

    public void setMoney(String str) {
        this.money = str;
    }

    public Long getState() {
        return this.state;
    }

    public void setState(Long l) {
        this.state = l;
    }

    public String getUserid() {
        return this.userid;
    }

    public void setUserid(String str) {
        this.userid = str;
    }

    public String getSchoolid() {
        return this.schoolid;
    }

    public void setSchoolid(String str) {
        this.schoolid = str;
    }
}
package com.example.is.bean.quan;

import java.util.Date;

public class ZanEntity {
    private String id;
    private String msgid;
    private Date zanTime;
    private QuanUser zanUser;

    public QuanUser getZanUser() {
        return this.zanUser;
    }

    public void setZanUser(QuanUser quanUser) {
        this.zanUser = quanUser;
    }

    public Date getZanTime() {
        return this.zanTime;
    }

    public void setZanTime(Date date) {
        this.zanTime = date;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getMsgid() {
        return this.msgid;
    }

    public void setMsgid(String str) {
        this.msgid = str;
    }
}
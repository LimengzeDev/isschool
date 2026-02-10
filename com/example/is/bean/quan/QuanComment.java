package com.example.is.bean.quan;

import java.util.Date;

public class QuanComment {
    private String content;
    private String id;
    private Date sendTime;
    private QuanUser sendUser;
    private String talkId;
    private QuanUser toUser;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getTalkId() {
        return this.talkId;
    }

    public void setTalkId(String str) {
        this.talkId = str;
    }

    public QuanUser getSendUser() {
        return this.sendUser;
    }

    public void setSendUser(QuanUser quanUser) {
        this.sendUser = quanUser;
    }

    public QuanUser getToUser() {
        return this.toUser;
    }

    public void setToUser(QuanUser quanUser) {
        this.toUser = quanUser;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public Date getSendTime() {
        return this.sendTime;
    }

    public void setSendTime(Date date) {
        this.sendTime = date;
    }
}
package com.example.is.bean.webservice;

public class ChatInfo {
    private String message;
    private String sender;
    private String sendernick;
    private String sendtime;

    public String getSender() {
        return this.sender;
    }

    public void setSender(String str) {
        this.sender = str;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public String getSendernick() {
        return this.sendernick;
    }

    public void setSendernick(String str) {
        this.sendernick = str;
    }

    public String getSendtime() {
        return this.sendtime;
    }

    public void setSendtime(String str) {
        this.sendtime = str;
    }
}
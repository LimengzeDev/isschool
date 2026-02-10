package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class SendYWMessageJsonBean {
    @SerializedName("content")
    private String content;
    @SerializedName("msgtype")
    private String msgtype;
    @SerializedName("summary")
    private String summary;

    public String getMsgtype() {
        return this.msgtype;
    }

    public void setMsgtype(String str) {
        this.msgtype = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getSummary() {
        return this.summary;
    }

    public void setSummary(String str) {
        this.summary = str;
    }
}
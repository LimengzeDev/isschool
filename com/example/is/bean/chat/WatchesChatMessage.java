package com.example.is.bean.chat;

public class WatchesChatMessage {
    private String authorId;
    private String authorNick;
    private String authorPhoto;
    private Direct direct;
    private String id;
    private WatchesChatMessageBody msgBody;
    private String receiverId;
    private String receiverNick;
    private String receiverPhoto;
    private Type type;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public enum Direct {
        SEND,
        RECEIVE
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public enum Type {
        TXT,
        IMAGE,
        VIDEO,
        LOCATION,
        VOICE,
        FILE,
        CMD,
        CUSTOM
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public Direct getDirect() {
        return this.direct;
    }

    public void setDirect(Direct direct) {
        this.direct = direct;
    }

    public Type getType() {
        return this.type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getAuthorId() {
        return this.authorId;
    }

    public void setAuthorId(String str) {
        this.authorId = str;
    }

    public String getAuthorNick() {
        return this.authorNick;
    }

    public void setAuthorNick(String str) {
        this.authorNick = str;
    }

    public String getAuthorPhoto() {
        return this.authorPhoto;
    }

    public void setAuthorPhoto(String str) {
        this.authorPhoto = str;
    }

    public String getReceiverId() {
        return this.receiverId;
    }

    public void setReceiverId(String str) {
        this.receiverId = str;
    }

    public String getReceiverNick() {
        return this.receiverNick;
    }

    public void setReceiverNick(String str) {
        this.receiverNick = str;
    }

    public String getReceiverPhoto() {
        return this.receiverPhoto;
    }

    public void setReceiverPhoto(String str) {
        this.receiverPhoto = str;
    }

    public WatchesChatMessageBody getMsgBody() {
        return this.msgBody;
    }

    public void setMsgBody(WatchesChatMessageBody watchesChatMessageBody) {
        this.msgBody = watchesChatMessageBody;
    }
}
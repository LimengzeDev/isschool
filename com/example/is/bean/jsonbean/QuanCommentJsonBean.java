package com.example.is.bean.jsonbean;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.google.gson.annotations.SerializedName;

public class QuanCommentJsonBean {
    @SerializedName("content")
    private String content;
    @SerializedName("createTime")
    private String createTime;
    @SerializedName("id")
    private String id;
    @SerializedName(JThirdPlatFormInterface.KEY_MSG_ID)
    private String msg_id;
    @SerializedName("photo")
    private String photo;
    @SerializedName("replayName")
    private String replayName;
    @SerializedName("replaySlid")
    private String replaySlid;
    @SerializedName("replyId")
    private String replyId;
    @SerializedName("sl_id")
    private String sl_id;
    @SerializedName("userId")
    private String userId;
    @SerializedName("userName")
    private String userName;

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public String getMsg_id() {
        return this.msg_id;
    }

    public void setMsg_id(String str) {
        this.msg_id = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getSl_id() {
        return this.sl_id;
    }

    public void setSl_id(String str) {
        this.sl_id = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getPhoto() {
        return this.photo;
    }

    public void setPhoto(String str) {
        this.photo = str;
    }

    public String getReplyId() {
        return this.replyId;
    }

    public void setReplyId(String str) {
        this.replyId = str;
    }

    public String getReplaySlid() {
        return this.replaySlid;
    }

    public void setReplaySlid(String str) {
        this.replaySlid = str;
    }

    public String getReplayName() {
        return this.replayName;
    }

    public void setReplayName(String str) {
        this.replayName = str;
    }
}
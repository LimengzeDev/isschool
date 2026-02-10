package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class CommentJsonBean {
    @SerializedName("messageRepliesId")
    private String commentID;
    @SerializedName("flag")
    private boolean flag;

    public boolean isFlag() {
        return this.flag;
    }

    public void setFlag(boolean z) {
        this.flag = z;
    }

    public String getCommentID() {
        return this.commentID;
    }

    public void setCommentID(String str) {
        this.commentID = str;
    }
}
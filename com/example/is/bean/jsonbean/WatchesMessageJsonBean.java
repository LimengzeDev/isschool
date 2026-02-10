package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class WatchesMessageJsonBean {
    @SerializedName("authorId")
    private String authorId;
    @SerializedName("authorIdPhoto")
    private String authorIdPhoto;
    @SerializedName("authorName")
    private String authorName;
    @SerializedName("id")
    private String id;
    @SerializedName("msgContent")
    private String msgType;
    @SerializedName("receiverId")
    private String receiverId;
    @SerializedName("receiverName")
    private String receiverName;
    @SerializedName("receiverPhoto")
    private String receiverPhoto;
}
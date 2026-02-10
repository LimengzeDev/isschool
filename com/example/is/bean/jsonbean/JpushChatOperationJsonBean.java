package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class JpushChatOperationJsonBean {
    @SerializedName("adminId")
    private String adminId;
    @SerializedName("chatRoomId")
    private String chatRoomId;
    @SerializedName("operationFlag")
    private String operationFlag;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class OperationType {
        public static final String BLOCK_USER = "blockUser";
        public static final String CANCLE_BLOCK = "cancelBlock";

        public OperationType() {
        }
    }

    public String getOperationFlag() {
        return this.operationFlag;
    }

    public void setOperationFlag(String str) {
        this.operationFlag = str;
    }

    public String getChatRoomId() {
        return this.chatRoomId;
    }

    public void setChatRoomId(String str) {
        this.chatRoomId = str;
    }

    public String getAdminId() {
        return this.adminId;
    }

    public void setAdminId(String str) {
        this.adminId = str;
    }
}
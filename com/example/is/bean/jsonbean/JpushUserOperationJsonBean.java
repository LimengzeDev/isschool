package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class JpushUserOperationJsonBean {
    @SerializedName("msg")
    private String msg;
    @SerializedName("operationFlag")
    private String operationFlag;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class OperationType {
        public static final String LOGOUT_USER = "logout";

        public OperationType() {
        }
    }

    public String getOperationFlag() {
        return this.operationFlag;
    }

    public void setOperationFlag(String str) {
        this.operationFlag = str;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class JPushJsonBean {
    @SerializedName("operationParam")
    private String operationParam;
    @SerializedName("operationType")
    private String operationType;
    @SerializedName("protocolVersion")
    private String protocolVersion;

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class OperationType {
        public static final String ACTIVITY = "activity";
        public static final String CHAT_OPERATION = "chat_operation";
        public static final String PHONE_OPERATION = "phone_operation";
        public static final String USER_OPERATION = "user_operation";
        public static final String WEB = "web";

        public OperationType() {
        }
    }

    public String getOperationType() {
        return this.operationType;
    }

    public void setOperationType(String str) {
        this.operationType = str;
    }

    public String getOperationParam() {
        return this.operationParam;
    }

    public void setOperationParam(String str) {
        this.operationParam = str;
    }

    public String getProtocolVersion() {
        return this.protocolVersion;
    }

    public void setProtocolVersion(String str) {
        this.protocolVersion = str;
    }
}
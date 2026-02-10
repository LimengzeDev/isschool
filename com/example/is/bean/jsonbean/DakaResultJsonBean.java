package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class DakaResultJsonBean {
    @SerializedName("data")
    private DakaResult data;
    @SerializedName("msg")
    private String msg;
    @SerializedName("status")
    private int status;

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public DakaResult getData() {
        return this.data;
    }

    public void setData(DakaResult dakaResult) {
        this.data = dakaResult;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    /* loaded from: /data/np/file-convert/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a/20260209101854ba07d6d4-414d-42a9-a678-47dcdadd209a.dex */
    public class DakaResult {
        @SerializedName("continueflag")
        private String continueflag;
        @SerializedName("flag")
        private String flag;

        public DakaResult() {
        }

        public String getFlag() {
            return this.flag;
        }

        public void setFlag(String str) {
            this.flag = str;
        }

        public String getContinueflag() {
            return this.continueflag;
        }

        public void setContinueflag(String str) {
            this.continueflag = str;
        }
    }
}
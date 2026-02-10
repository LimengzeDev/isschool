package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class HXRegisterJsonBean {
    @SerializedName("message")
    private String message;
    @SerializedName("success")
    private boolean success;

    public boolean isSuccess() {
        return this.success;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }
}
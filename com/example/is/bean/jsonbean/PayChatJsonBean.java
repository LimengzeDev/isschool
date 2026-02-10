package com.example.is.bean.jsonbean;

import com.google.gson.annotations.SerializedName;

public class PayChatJsonBean {
    @SerializedName("chatPayMoney")
    private String chatPayMoney;
    @SerializedName("chatPayName")
    private String chatPayName;
    @SerializedName("chatPayValidity")
    private String chatPayValidity;

    public String getChatPayMoney() {
        return this.chatPayMoney;
    }

    public void setChatPayMoney(String str) {
        this.chatPayMoney = str;
    }

    public String getChatPayName() {
        return this.chatPayName;
    }

    public void setChatPayName(String str) {
        this.chatPayName = str;
    }

    public String getChatPayValidity() {
        return this.chatPayValidity;
    }

    public void setChatPayValidity(String str) {
        this.chatPayValidity = str;
    }
}
package com.google.firebase.auth;

public class GetTokenResult {
    private String zzdxs;

    public GetTokenResult(String str) {
        this.zzdxs = str;
    }

    public String getToken() {
        return this.zzdxs;
    }
}
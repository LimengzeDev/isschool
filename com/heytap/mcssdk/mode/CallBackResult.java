package com.heytap.mcssdk.mode;

import com.heytap.msp.push.mode.BaseMode;
import java.util.List;

public class CallBackResult extends BaseMode {
    private static final String SPLITTER = "&";
    private String mAppKey;
    private String mAppPackage;
    private String mAppSecret;
    private int mCommand;
    private String mContent;
    private String mRegisterID;
    private int mResponseCode = -2;
    private String mSdkVersion;

    @Override // com.heytap.msp.push.mode.BaseMode
    public int getType() {
        return 4105;
    }

    public String getAppKey() {
        return this.mAppKey;
    }

    public void setAppKey(String str) {
        this.mAppKey = str;
    }

    public String getAppSecret() {
        return this.mAppSecret;
    }

    public void setAppSecret(String str) {
        this.mAppSecret = str;
    }

    public String getRegisterID() {
        return this.mRegisterID;
    }

    public void setRegisterID(String str) {
        this.mRegisterID = str;
    }

    public String getSdkVersion() {
        return this.mSdkVersion;
    }

    public void setSdkVersion(String str) {
        this.mSdkVersion = str;
    }

    public int getCommand() {
        return this.mCommand;
    }

    public void setCommand(int i) {
        this.mCommand = i;
    }

    public String getContent() {
        return this.mContent;
    }

    public void setContent(String str) {
        this.mContent = str;
    }

    public int getResponseCode() {
        return this.mResponseCode;
    }

    public void setResponseCode(int i) {
        this.mResponseCode = i;
    }

    public static <T> String parseToString(List<T> list) {
        StringBuilder sb = new StringBuilder();
        for (T t : list) {
            sb.append(t);
            sb.append("&");
        }
        return sb.toString();
    }

    public String getAppPackage() {
        return this.mAppPackage;
    }

    public void setAppPackage(String str) {
        this.mAppPackage = str;
    }

    public String toString() {
        return "CallBackResult{, mRegisterID='" + this.mRegisterID + "', mSdkVersion='" + this.mSdkVersion + "', mCommand=" + this.mCommand + "', mContent='" + this.mContent + "', mAppPackage=" + this.mAppPackage + "', mResponseCode=" + this.mResponseCode + '}';
    }
}
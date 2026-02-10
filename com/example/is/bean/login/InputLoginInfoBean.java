package com.example.is.bean.login;

import com.xckj.base.Utils.tool.IsStringUtil;
import com.xckj.base.Utils.tool.MDCodingUtil;
import java.io.Serializable;

public class InputLoginInfoBean implements Serializable {
    private String APPVersion;
    private String encryptedPassword;
    private String language;
    private String loginInputID;
    private String loginInterfaceIP;
    private String password;
    private String phone;
    private String schoolId;
    private String smsCode;
    private String smsLoginToken;
    private String smsPhone;
    private String smsVerifyToken;
    private String token;
    private String userId;
    private String userName;

    public String getSchoolId() {
        return this.schoolId;
    }

    public void setSchoolId(String str) {
        this.schoolId = str;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String str) {
        this.phone = str;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public String getEncryptedPassword() {
        if (IsStringUtil.isEmpty(this.encryptedPassword)) {
            if (IsStringUtil.isEmpty(this.password)) {
                return "";
            }
            return MDCodingUtil.md5Coding("isphone" + this.password);
        }
        return this.encryptedPassword;
    }

    public void setEncryptedPassword(String str) {
        this.encryptedPassword = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public String getLoginInputID() {
        return this.loginInputID;
    }

    public void setLoginInputID(String str) {
        this.loginInputID = str;
    }

    public String getLanguage() {
        return this.language;
    }

    public void setLanguage(String str) {
        this.language = str;
    }

    public String getLoginInterfaceIP() {
        return this.loginInterfaceIP;
    }

    public void setLoginInterfaceIP(String str) {
        this.loginInterfaceIP = str;
    }

    public String getSmsCode() {
        return this.smsCode;
    }

    public void setSmsCode(String str) {
        this.smsCode = str;
    }

    public String getSmsLoginToken() {
        return this.smsLoginToken;
    }

    public void setSmsLoginToken(String str) {
        this.smsLoginToken = str;
    }

    public String getSmsVerifyToken() {
        return this.smsVerifyToken;
    }

    public void setSmsVerifyToken(String str) {
        this.smsVerifyToken = str;
    }

    public String getSmsPhone() {
        return this.smsPhone;
    }

    public void setSmsPhone(String str) {
        this.smsPhone = str;
    }

    public String getAPPVersion() {
        return this.APPVersion;
    }

    public void setAPPVersion(String str) {
        this.APPVersion = str;
    }

    public void cleanInfo() {
        this.schoolId = "";
        this.userId = "";
        this.phone = "";
        this.password = "";
        this.encryptedPassword = "";
        this.userName = "";
        this.token = "";
        this.language = "";
        this.loginInputID = "";
        this.loginInterfaceIP = "";
        this.smsCode = "";
        this.smsLoginToken = "";
        this.smsVerifyToken = "";
        this.smsPhone = "";
        this.APPVersion = "";
    }

    public void cleanInfoWithoutSms() {
        this.schoolId = "";
        this.userId = "";
        this.phone = "";
        this.password = "";
        this.encryptedPassword = "";
        this.userName = "";
        this.token = "";
        this.language = "";
        this.loginInputID = "";
        this.loginInterfaceIP = "";
        this.APPVersion = "";
    }
}
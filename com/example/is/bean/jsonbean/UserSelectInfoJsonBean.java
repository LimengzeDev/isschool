package com.example.is.bean.jsonbean;

import com.example.is.bean.jsonbean.LoginGetFlagJsonBean;
import com.google.gson.annotations.SerializedName;

public class UserSelectInfoJsonBean {
    @SerializedName("encryptedPassword")
    private String encryptedPassword;
    @SerializedName("phone")
    private String phone;
    @SerializedName("schoolid")
    private String schoolId;
    @SerializedName("schoolname")
    private String schoolName;
    @SerializedName("userid")
    private String userId;
    @SerializedName("username")
    private String userName;
    @SerializedName("usertype")
    private String userType;
    @SerializedName("webServerHttp")
    private String webServerHttp;

    public UserSelectInfoJsonBean() {
    }

    public UserSelectInfoJsonBean(LoginGetFlagJsonBean.LoginUserInfoBean loginUserInfoBean) {
        this.schoolId = loginUserInfoBean.getSchoolid();
        this.schoolName = loginUserInfoBean.getSchoolname();
        this.userId = loginUserInfoBean.getUserid();
        this.userName = loginUserInfoBean.getUsername();
        this.userType = loginUserInfoBean.getUsertype();
        this.webServerHttp = loginUserInfoBean.getWebServerHttp();
        this.encryptedPassword = loginUserInfoBean.getMixPassword();
        this.phone = loginUserInfoBean.getTel();
    }

    public String getSchoolId() {
        return this.schoolId;
    }

    public void setSchoolId(String str) {
        this.schoolId = str;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public void setSchoolName(String str) {
        this.schoolName = str;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setUserName(String str) {
        this.userName = str;
    }

    public String getUserType() {
        return this.userType;
    }

    public void setUserType(String str) {
        this.userType = str;
    }

    public String getWebServerHttp() {
        return this.webServerHttp;
    }

    public void setWebServerHttp(String str) {
        this.webServerHttp = str;
    }

    public String getEncryptedPassword() {
        return this.encryptedPassword;
    }

    public void setEncryptedPassword(String str) {
        this.encryptedPassword = str;
    }

    public String getPhone() {
        return this.phone;
    }

    public void setPhone(String str) {
        this.phone = str;
    }
}